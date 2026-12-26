package com.spring.interceptores.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InterController{

    @GetMapping("/saludo")
    public String saludar(){
        return "Probando interceptores...";
    }

}