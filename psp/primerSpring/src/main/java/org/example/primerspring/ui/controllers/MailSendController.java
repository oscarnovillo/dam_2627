package org.example.primerspring.ui.controllers;

import org.example.primerspring.ui.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/mail")
public class MailSendController {

    private final EmailService emailService;
    public MailSendController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping
    public String mensajeActivacion(String nombreUsuario, String codigoActivacion) {

            emailService.enviarEmailActivacion("ppepe@ll.com","juan","asñldjflksdflksjdflksdjf");
            return "ok";
    }
}
