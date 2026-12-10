package org.example.primerspring.ui.controllers;


import jakarta.servlet.http.HttpSession;
import org.example.primerspring.data.UserRepository;
import org.example.primerspring.data.mappers.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auth")
public class ActivacionController {

    private UserRepository userRepository;
    private UsuarioMapper  usuarioMapper;

    @Autowired
    public ActivacionController(UserRepository userRepository, UsuarioMapper usuarioMapper) {
        this.userRepository = userRepository;
        this.usuarioMapper = usuarioMapper;
    }


    @GetMapping("/activar")
    public String activar(@RequestParam String codigo, Model model) {

        var optUser = userRepository.findByCodigoActivacion(codigo);

        if (optUser.isEmpty()) {
            model.addAttribute("error", "no seas listillo");
            return "error";
        }
        var usuario = usuarioMapper.toModel(optUser.get()).withActivado(true);

        userRepository.save(usuarioMapper.toEntity(usuario));


        model.addAttribute("codigo", "usuario activado");
        return "activacion";

    }
}
