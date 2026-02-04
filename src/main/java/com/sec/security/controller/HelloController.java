package com.sec.security.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(Authentication a) {
        return "Hello, " + a.getName() + "!";
    }

    @GetMapping("/ciao")
    public String ciao() {
        return "Ciao";
    }
    
    @GetMapping("/hola")
    public String hola() {
        return "Hola";
    }
}
