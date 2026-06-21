package com.example.Banking.App.Backend.controller;

import com.example.Banking.App.Backend.dto.LoginRequest;
import com.example.Banking.App.Backend.dto.RegisterRequest;
import com.example.Banking.App.Backend.entity.User;
import com.example.Banking.App.Backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
    private final AuthService authService;

        @PostMapping("/register")
        public User register(
                @RequestBody RegisterRequest request) {

            return authService.register(request);
        }

        @PostMapping("/login")
        public String login(
                @RequestBody LoginRequest request) {

            return authService.login(request);
        }
    }