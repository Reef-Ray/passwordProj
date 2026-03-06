package com.example.loggin.controller;

import com.example.loggin.service.PasswordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PasswordController {

    private final PasswordService service;

    public PasswordController(PasswordService service) {
        this.service = service;
    }

    @GetMapping("/request")
    public List<String> getRequests() {
        return service.getRequests();
    }

    @GetMapping("/auth")
    public List<String> getAuth() {
        return service.getAuthenticated();
    }

    @GetMapping("/request/{username}")
    public String requestPassword(@PathVariable String username) {
        return service.requestPassword(username);
    }

    @GetMapping("/auth/{username}/{password}")
    public String authenticate(
            @PathVariable String username,
            @PathVariable String password) {

        if(service.authenticate(username, password)) {
            return "Authenticated";
        }

        return "Authentication failed";
    }

}