package com.example.als.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {


    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Hello User, welcome !!!";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Hello Admin, welcome to the admin page";
    }
}