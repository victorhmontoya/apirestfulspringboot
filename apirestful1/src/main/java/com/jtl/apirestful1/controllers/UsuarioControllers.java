package com.jtl.apirestful1.controllers;


import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jtl.apirestful1.models.Usuario;
import com.jtl.apirestful1.services.UsuarioServices;




@RestController
@RequestMapping("/usuario")
public class UsuarioControllers {
    
    @Autowired
    UsuarioServices usuarioServices;

    @GetMapping()
    public ArrayList<Usuario> obteneUsuarios() {
        return usuarioServices.obtenerUsuarios();
    }
    
    @PostMapping()
    public Usuario guardarUsuario(@RequestBody Usuario usuario) {
        return this.usuarioServices.guardarUsuario(usuario);
    }

    @GetMapping(path = "/id/{id}")
    public Optional<Usuario> obtenerusuarioporid(@PathVariable("id") Long id) {
        return this.usuarioServices.Buscarporid(id);
    }
    
    @GetMapping("/consultanombre")
    public ArrayList<Usuario> obtenerusuariopornombre(@RequestParam("nombre") String nombre) {
        return usuarioServices.Buscarpornombre(nombre);
    }

    @GetMapping("/consultaemail")
    public ArrayList<Usuario> obtenerusuarioporemail(@RequestParam("email") String email) {
        return usuarioServices.Buscarporemail(email);
    }
    
    @DeleteMapping(path = "/id/{id}")
    public String borrarusuarioporid (@PathVariable("id") Long id){
        String resultado=usuarioServices.EliminarUsuario(id);
        return resultado;

    }

    
}
