package com.jtl.apirestful1.controllers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jtl.apirestful1.models.Login;
import com.jtl.apirestful1.services.LoginService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    LoginService loginservice;

    @GetMapping()
    public ArrayList<Login> obtenerlogindata() {
        return loginservice.obtenerlogindata();
    }

    @PostMapping()
        public Login  guardarlogindata(@RequestBody Login login){
            return this.loginservice.guardarlogindata(login);
        }
    

   
    
}
