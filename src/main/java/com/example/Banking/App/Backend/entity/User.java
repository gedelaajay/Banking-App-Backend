package com.example.Banking.App.Backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="users")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {


        @Id
        @GeneratedValue(strategy=GenerationType.IDENTITY)
        private Long id;

        private String fullName;

        @Column(unique = true)
        private String email;

        private String password;

        @Column(unique = true)
        private String accountNumber;

        private Double balance;
    }