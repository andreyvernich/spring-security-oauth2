package org.example.securityoauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping
    public String admin() {
        return "Admin panel";
    }

    @GetMapping("/users")
    public String listUsers() {
        return "List of users (admin only)";
    }
}
