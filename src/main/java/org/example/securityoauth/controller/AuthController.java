package org.example.securityoauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @GetMapping("/")
    public String home() {
        return "Home";
    }

    @GetMapping("/login")
    public String login() {
        return "Redirecting to /oauth2/authorization/github)";
    }

    @GetMapping("/error")
    public String error() {
        return "An error occurred.";
    }
}
