package com.example.Banking.App.Backend.service;

import com.example.Banking.App.Backend.entity.User;
import com.example.Banking.App.Backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {





        private final UserRepository userRepository;

        public User getAccount(String email) {

            return userRepository
                    .findByEmail(email)
                    .orElseThrow(
                            () -> new RuntimeException("User Not Found")
                    );
        }
    }

