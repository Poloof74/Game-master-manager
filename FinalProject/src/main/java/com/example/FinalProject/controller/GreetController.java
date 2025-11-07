package com.example.FinalProject.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/greet")
public class GreetController {

    @GetMapping
    public String greet() {
        return "Hello to the adventure game API!";
    }


    @GetMapping("/personal")
    public String greetPersonal() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return "Hello, to the adventure game API " + username+" !\n" +
                "To start a new adventure and select a character class, use the endpoint /api/adventure/character/start.";
    }
}
