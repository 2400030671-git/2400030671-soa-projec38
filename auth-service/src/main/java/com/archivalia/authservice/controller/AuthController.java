package com.archivalia.authservice.controller;

import com.archivalia.authservice.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // Simple user validation for our project
        if (username.equals("admin") && password.equals("admin123")) {

            return JwtUtil.generateToken(username);
        }

        return "Invalid username or password";
    }
}