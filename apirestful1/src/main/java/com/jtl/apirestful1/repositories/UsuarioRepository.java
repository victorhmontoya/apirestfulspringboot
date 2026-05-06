package com.jtl.apirestful1.repositories;

import java.util.ArrayList;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jtl.apirestful1.models.Usuario;


@Repository
public interface UsuarioRepository extends CrudRepository<Usuario,Long>{
    public abstract ArrayList<Usuario> findByEmail(String email);
    public abstract ArrayList<Usuario> findByNombre(String nombre);
} 
