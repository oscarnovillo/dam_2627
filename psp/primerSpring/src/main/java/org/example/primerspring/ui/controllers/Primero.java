package org.example.primerspring.ui.controllers;

import jakarta.websocket.server.PathParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/primer")
public class Primero {


    @RequestMapping
    public String mostrarPagina(@RequestParam int num, Model model) {
        model.addAttribute("titulo", "Mensaje");
        return "primero";
    }
}
