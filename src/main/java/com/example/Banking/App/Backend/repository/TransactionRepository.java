package com.example.Banking.App.Backend.repository;

import com.example.Banking.App.Backend.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
}
