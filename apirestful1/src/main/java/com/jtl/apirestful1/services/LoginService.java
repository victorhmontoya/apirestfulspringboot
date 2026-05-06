package com.jtl.apirestful1.services;

import java.util.ArrayList;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jtl.apirestful1.models.Login;

import com.jtl.apirestful1.repositories.LoginRepository;

@Service
public class LoginService {

    @Autowired
    LoginRepository loginrepository;
    
    public ArrayList<Login> obtenerlogindata(){
        return (ArrayList<Login>) loginrepository.findAll();
    }

     public Login guardarlogindata(Login login){
        return loginrepository.save(login); 
    }
}
