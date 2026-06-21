package com.example.Banking.App.Backend.controller;

import com.example.Banking.App.Backend.dto.TransferRequest;
import com.example.Banking.App.Backend.entity.Transaction;
import com.example.Banking.App.Backend.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {



        private final TransactionService transactionService;

        @PostMapping("/transfer")
        public String transferMoney(
                @RequestBody TransferRequest request) {

            return transactionService.transferMoney(request);
        }

        @GetMapping("/history")
        public List<Transaction> history() {

            return transactionService.history();
        }
    }