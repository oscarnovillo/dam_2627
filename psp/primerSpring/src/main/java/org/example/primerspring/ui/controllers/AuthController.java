package org.example.primerspring.ui.controllers;

import dev.samstevens.totp.exceptions.QrGenerationException;
import jakarta.servlet.http.HttpSession;


import lombok.val;
import org.example.primerspring.data.UserRepository;
import org.example.primerspring.data.mappers.UsuarioMapper;
import org.example.primerspring.data.modelo.UserEntity;
import org.example.primerspring.domain.modelo.Usuario;
import org.example.primerspring.ui.dto.*;
import org.example.primerspring.ui.service.AuthService;
import org.example.primerspring.ui.service.EmailService;
import org.example.primerspring.ui.service.TotpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.SecureRandom;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final TotpService totpService;
    private final UserRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;


   private final UsuarioMapper userMapper;

    public AuthController(AuthService authService, TotpService totpService, UserRepository usuarioRepository, PasswordEncoder passwordEncoder, EmailService emailService, UsuarioMapper userMapper) {
        this.authService = authService;
        this.totpService = totpService;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
        this.userMapper = userMapper;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpSession session) {
        Optional<Usuario> usuario = authService.login(request.username(), request.password(), session);


        if (usuario.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Login exitoso");
            response.put("usuario", Map.of(
                "id", usuario.get().id(),
                "username", usuario.get().username(),
                "email", usuario.get().email(),
                "nombre", usuario.get().nombre()
                //"rol", usuario.get().rol()
            ));
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
            .body(Map.of("success", false, "message", "Credenciales inválidas"));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistroRequest request) {
        if (usuarioRepository.existsByName(request.username())) {
            return ResponseEntity.badRequest()
                .body(Map.of("success", false, "message", "El username ya existe"));
        }

        // Hashear la contraseña antes de guardar
        String hashedPassword = passwordEncoder.encode(request.password());
        String codigoActivacion = UUID.randomUUID().toString();

        SecureRandom sr =  new SecureRandom();
        byte [] secure = new byte[16];
        sr.nextBytes(secure);
        String codigoActivacionSecure = new String(Base64.getUrlEncoder().encode(secure));

        Usuario nuevoUsuario = new Usuario(
            null,
            request.username(),
            hashedPassword,
            request.email(),
            request.nombre(),
            "USER",
                codigoActivacionSecure,
                false
        );

        // Generar código de activación aleatorio

        emailService.enviarEmailActivacion(nuevoUsuario.email(), nuevoUsuario.nombre(), nuevoUsuario.codigoActivacion());


        Usuario usuarioGuardado = userMapper.toModel(usuarioRepository.save(userMapper.toEntity(nuevoUsuario)));

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(Map.of(
                "success", true,
                "message", "Usuario registrado exitosamente",
                "usuario", Map.of(
                    "id", usuarioGuardado.id(),
                    "username", usuarioGuardado.username(),
                    "email", usuarioGuardado.email(),
                    "nombre", usuarioGuardado.nombre()
                )
            ));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        authService.logout(session);
        return ResponseEntity.ok(Map.of("success", true, "message", "Logout exitoso"));
    }

    @GetMapping("/session")
    public ResponseEntity<?> checkSession(HttpSession session) {
        if (authService.isAuthenticated(session)) {
            Long usuarioId = authService.getUsuarioIdFromSession(session);
            Optional<UserEntity> usuario = usuarioRepository.findById(usuarioId);

            if (usuario.isPresent()) {
                val user = userMapper.toModel(usuario.get());
                return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "usuario", Map.of(
                        "id", user.id(),
                        "username", user.username(),
                        "email", user.email(),
                        "nombre", user.nombre(),
                        "rol", user.rol()
                    )
                ));
            }
        }

        return ResponseEntity.ok(Map.of("authenticated", false));
    }



    // ============== ENDPOINTS 2FA (TOTP) ==============

    @PostMapping("/2fa/enable")
    public ResponseEntity<?> enable2FA(HttpSession session) {
        // Verificar que el usuario esté autenticado
        if (!authService.isAuthenticated(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "No autenticado"));
        }

        Long usuarioId = authService.getUsuarioIdFromSession(session);
        Optional<UserEntity> usuarioOpt = usuarioRepository.findById(usuarioId);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "message", "Usuario no encontrado"));
        }

        UserEntity usuario = usuarioOpt.get();

        try {
            // Generar secreto TOTP
            String secret = totpService.generateSecret();

            // Generar QR code
            String qrCodeUri = totpService.generateQrCodeImageUri(
                    secret,
                    usuario.getName(),
                    "MiAplicacion" // Nombre de tu app que aparecerá en Google Authenticator
            );

            // Guardar el secreto temporalmente (aún no activado)
            usuario.setTwoFactorEnabled(false);
            usuario.setTwoFactorSecret(secret); // Aún no activado hasta confirmar
            usuarioRepository.save(usuario);

            Enable2FAResponse response = new Enable2FAResponse(
                    secret,
                    qrCodeUri,
                    "Escanea el código QR con tu aplicación autenticadora (Google Authenticator, Authy, etc.) y confirma con un código"
            );

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "data", response
            ));
        } catch (QrGenerationException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("success", false, "message", "Error generando código QR: " + e.getMessage()));
        }
    }

    @PostMapping("/2fa/confirm")
    public ResponseEntity<?> confirm2FA(@RequestBody Confirm2FARequest request, HttpSession session) {
        // Verificar que el usuario esté autenticado
        if (!authService.isAuthenticated(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "No autenticado"));
        }

        Long usuarioId = authService.getUsuarioIdFromSession(session);
        Optional<UserEntity> usuarioOpt = usuarioRepository.findById(usuarioId);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "message", "Usuario no encontrado"));
        }

        UserEntity usuario = usuarioOpt.get();

        // Verificar que tiene un secreto pendiente
        if (usuario.getTwoFactorSecret() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "message", "No hay un proceso de habilitación 2FA pendiente"));
        }

        // Verificar el código TOTP
        boolean isValid = totpService.verifyCode(usuario.getTwoFactorSecret(), request.code());

        if (!isValid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "Código inválido. Verifica que tu app esté sincronizada correctamente."));
        }

        // Activar 2FA
        usuario.setTwoFactorEnabled (true);
        usuarioRepository.save(usuario);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Autenticación de dos factores activada correctamente"
        ));
    }

    @PostMapping("/2fa/disable")
    public ResponseEntity<?> disable2FA(HttpSession session) {
        // Verificar que el usuario esté autenticado
        if (!authService.isAuthenticated(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "No autenticado"));
        }

        Long usuarioId = authService.getUsuarioIdFromSession(session);
        Optional<UserEntity> usuarioOpt = usuarioRepository.findById(usuarioId);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "message", "Usuario no encontrado"));
        }

        UserEntity usuario = usuarioOpt.get();
        usuario.setTwoFactorEnabled(false);
        usuarioRepository.save(usuario);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Autenticación de dos factores desactivada"
        ));
    }

    @PostMapping("/2fa/verify")
    public ResponseEntity<?> verify2FA(@RequestBody Verify2FARequest request, HttpSession session) {
        // Verificar que hay un login pendiente de 2FA
        String pendingUsername = (String) session.getAttribute("pendingTwoFactorUsername");

        if (pendingUsername == null || !pendingUsername.equals(request.username())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "No hay un login pendiente de verificación 2FA"));
        }

        Optional<UserEntity> usuarioOpt = usuarioRepository.findByName(request.username());

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "Usuario no encontrado"));
        }

        UserEntity usuario = usuarioOpt.get();

        // Verificar que tiene 2FA habilitado
        if (!Boolean.TRUE.equals(usuario.getTwoFactorEnabled()) || usuario.getTwoFactorSecret() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("success", false, "message", "El usuario no tiene 2FA habilitado"));
        }

        // Verificar el código TOTP
        boolean isValid = totpService.verifyCode(usuario.getTwoFactorSecret(), request.code());

        if (!isValid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "Código de verificación inválido"));
        }

        // Código válido - completar el login
        session.removeAttribute("pendingTwoFactorUsername");
        session.setAttribute("usuarioId", usuario.getId());
        session.setAttribute("username", usuario.getName());
        session.setAttribute("rol", usuario.getRoles());

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Login completado exitosamente",
                "usuario", usuario
        ));
    }


    @GetMapping("/2fa/status")
    public ResponseEntity<?> get2FAStatus(HttpSession session) {
        if (!authService.isAuthenticated(session)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("success", false, "message", "No autenticado"));
        }

        Long usuarioId = authService.getUsuarioIdFromSession(session);
        Optional<UserEntity> usuarioOpt = usuarioRepository.findById(usuarioId);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "message", "Usuario no encontrado"));
        }

        UserEntity usuario = usuarioOpt.get();

        return ResponseEntity.ok(Map.of(
                "success", true,
                "twoFactorEnabled", usuario.getTwoFactorEnabled()
        ));
    }

}
