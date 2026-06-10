package com.sarah.aservice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/start")
public class InicioController {

    @GetMapping
    public String inicio() {
        return "vistas/inicio";
    }

    @GetMapping("/contacto")
    public String contacto() {
        return "vistas/contacto";
    }
    @GetMapping("/")
    public String redirigirInicio() {
        return "redirect:/start";
    }
}
