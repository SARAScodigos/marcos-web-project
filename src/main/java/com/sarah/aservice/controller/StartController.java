package com.sarah.aservice.controller;

import com.sarah.aservice.entity.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/saludar")
public class StartController {

    private List<Usuario> listaUsuarios = new ArrayList<>();
    public StartController() {
        listaUsuarios.add(new Usuario(1L, "Carlos", 20));
        listaUsuarios.add(new Usuario(2L, "Luisa", 30));
        listaUsuarios.add(new Usuario(3L, "Diego", 40));
        listaUsuarios.add(new Usuario(4L, "Rosa", 50));
    }

    @GetMapping
    public String saludar (){
        return "Buenos dias pequeño hijos de tu maaa";
    }

    @GetMapping("/{id}")
    public Usuario obtenerUsuarios(@PathVariable int id)
    {
        return listaUsuarios.stream().filter( u->u.getId()==id).findFirst().orElse(null);
    }
    @GetMapping("/all")
    public List<Usuario> getListaUsuarios(){
        return listaUsuarios;
    }

    @PostMapping
    public Usuario crearUsuario (@RequestBody Usuario nuevoUsuario){
        listaUsuarios.add(nuevoUsuario);
        return nuevoUsuario;
    }
    @PutMapping("/{id}")
    public Usuario updateUsuario (@PathVariable int id, Usuario updateUsuario){
        return listaUsuarios.stream().filter(user->user.getId()==id).findFirst().map(userA-> {
            userA.setEdad(updateUsuario.getEdad());
            userA.setNombre(updateUsuario.getNombre());
            return userA;
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable int id){
        boolean userA = listaUsuarios.removeIf(u->u.getId()==id);
        if (userA){
            return "El usuario se ha eliminado" + id + "Eliminado";
        } else{
            return "no hay nadie con ese ID";
        }
    }

}
