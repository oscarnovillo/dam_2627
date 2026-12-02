package org.example.primerspring.ui.service;

import jakarta.servlet.http.HttpSession;

import org.example.primerspring.data.UserRepository;
import org.example.primerspring.data.mappers.UsuarioMapper;
import org.example.primerspring.data.modelo.UserEntity;
import org.example.primerspring.domain.modelo.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    public AuthService(UserRepository usuarioRepository, PasswordEncoder passwordEncoder, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
    }

    public Optional<Usuario> login(String username, String password, HttpSession session) {
        Optional<UserEntity> usuario = usuarioRepository.findByName(username);

        // Verificar la contraseña usando BCrypt
        if (usuario.isPresent() && passwordEncoder.matches(password, usuario.get().getPassword())) {
            // Guardamos el usuario en la sesión
            session.setAttribute("usuario", usuario);
            return Optional.ofNullable(usuarioMapper.toModel(usuario.get()));
        }

        return Optional.empty();
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }

    public boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    public Long getUsuarioIdFromSession(HttpSession session) {
        return ((Usuario) session.getAttribute("usuario")).id();
    }

    public String getRolFromSession(HttpSession session) {
        return (String) session.getAttribute("rol");
    }

    public boolean isAdmin(HttpSession session) {
        String rol = getRolFromSession(session);
        return "ADMIN".equals(rol);
    }
}
