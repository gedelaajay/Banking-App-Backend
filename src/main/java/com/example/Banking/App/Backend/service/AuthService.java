package com.example.Banking.App.Backend.service;

import com.example.Banking.App.Backend.dto.LoginRequest;
import com.example.Banking.App.Backend.dto.RegisterRequest;
import com.example.Banking.App.Backend.entity.User;
import com.example.Banking.App.Backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;

        private final BCryptPasswordEncoder passwordEncoder;

        public User register(RegisterRequest request) {

            User user = User.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .password(
                            passwordEncoder.encode(
                                    request.getPassword()
                            )
                    )
                    .accountNumber(generateAccountNumber())
                    .balance(1000.0)
                    .build();

            return userRepository.save(user);
        }

        public String login(LoginRequest request) {

            User user = userRepository
                    .findByEmail(request.getEmail())
                    .orElseThrow(
                            () -> new RuntimeException(
                                    "User Not Found"
                            )
                    );

            boolean matched =
                    passwordEncoder.matches(
                            request.getPassword(),
                            user.getPassword()
                    );

            if (!matched) {
                throw new RuntimeException(
                        "Invalid Password"
                );
            }

            return "Login Successful";
        }

        private String generateAccountNumber() {

            return "ACC" +
                    (100000 + new Random().nextInt(900000));
        }
    }