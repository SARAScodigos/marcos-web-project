package com.sarah.aservice.controller;


import com.sarah.aservice.entity.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    private List<Usuario> listaUsuarios = new ArrayList<>();
    private Long idUsuario=1L;

    public UsuarioController () {
        listaUsuarios.add(new Usuario(idUsuario++, "Usuario1", 18));
        listaUsuarios.add(new Usuario(idUsuario++, "Usuario2", 19));
        listaUsuarios.add(new Usuario(idUsuario++, "Usuario3", 17));
        listaUsuarios.add(new Usuario(idUsuario++, "Usuario4", 17));

    }

    @GetMapping("/all")
    public  String vistaUsuario(Model model) {
        model.addAttribute("papasUsuarios", listaUsuarios);
        return "listaUsuarios";
    }

    @GetMapping("/nuevo")
    public  String nuevoUsuario(Model model) {
        model.addAttribute("usuarios", new Usuario());
        return "crearUsuario";
    }

    @PostMapping
    public String guardarUsuario(@ModelAttribute Usuario usuario) {
        usuario.setId(idUsuario++); //asiganar un id antes de añadirlo a la lista
        listaUsuarios.add(usuario);
        return "redirect:/usuarios/all";

    }
}
