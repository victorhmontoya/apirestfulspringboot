package com.jtl.apirestful1.services;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtl.apirestful1.models.Usuario;
import com.jtl.apirestful1.repositories.UsuarioRepository;

@Service
public class UsuarioServices {

    @Autowired
    UsuarioRepository usuarioRepository;

    public ArrayList<Usuario> obtenerUsuarios(){
        return (ArrayList<Usuario>) usuarioRepository.findAll();
    }

    public Usuario guardarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario); 
    }

    public Optional<Usuario> Buscarporid(Long id){
        return usuarioRepository.findById(id);
    }

    public ArrayList<Usuario> Buscarpornombre(String nombre){
        return usuarioRepository.findByNombre(nombre);
    }

    public ArrayList<Usuario> Buscarporemail(String email){
        return usuarioRepository.findByEmail(email);
    }

    public String EliminarUsuario(Long id){
        try{
            usuarioRepository.deleteById(id);
            return "usuario eliminado correctamente" ;
        }catch(Exception err){
            return "error eliminando usuario" + err;
        }
    }

}
