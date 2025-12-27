package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // Публичный endpoint
    @GetMapping("/")
    public String homePage() {
        return "Public API is working";
    }

    // Доступно только не авторизованным
    @GetMapping("/api/auth/info")
    @PreAuthorize("isAnonymous()")
    public String authInfo() {
        return "Please authenticate using REST API";
    }

    // Доступно только авторизованным
    @GetMapping("/api/profile")
    @PreAuthorize("isAuthenticated()")
    public Object profile(Authentication authentication) {
        return authentication.getPrincipal();
    }
}
