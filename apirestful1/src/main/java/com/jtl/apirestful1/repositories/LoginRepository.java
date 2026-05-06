package com.jtl.apirestful1.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.jtl.apirestful1.models.Login;

@Repository
public interface LoginRepository extends CrudRepository <Login,Long>{

    
} 
