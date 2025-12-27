package com.example.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/manager")
public class ManagerController {

    // Пример: manager dashboard
    @GetMapping("/dashboard")
    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    public String dashboard() {
        return "Manager dashboard";
    }

    // Пример: manager может создавать посты / контент
    @PostMapping("/content")
    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    public String createContent() {
        return "Content created by manager";
    }
}
