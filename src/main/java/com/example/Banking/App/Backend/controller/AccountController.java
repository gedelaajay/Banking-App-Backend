package com.example.Banking.App.Backend.controller;

import com.example.Banking.App.Backend.entity.User;
import com.example.Banking.App.Backend.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

        @GetMapping("/{email}")
        public User getAccount(
                @PathVariable String email) {

            return accountService.getAccount(email);
        }
    }

