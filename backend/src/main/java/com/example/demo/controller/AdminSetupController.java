package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.AuthService;

@RestController
@RequestMapping("/setup")
@Profile("local")
public class AdminSetupController {

    @Autowired
    private AuthService authService;

    @PostMapping("/create-admin")
    public String createAdmin(@RequestBody AdminRequest request) {

        authService.createAdmin(
            request.getUsername(),
            request.getEmail(),
            request.getPassword()
        );

        return "Admin account created successfully";
    }

    public static class AdminRequest {
        private String username;
        private String email;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}