package org.example.bai02_ss15.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping("/auth/register")
    public String register() {
        return "Register Success";
    }

    @PostMapping("/auth/login")
    public String login() {
        return "Login Success";
    }

    @GetMapping("/customers")
    public String customers() {
        return "Customer List";
    }

    @GetMapping("/services")
    public String services() {
        return "Service List";
    }
}