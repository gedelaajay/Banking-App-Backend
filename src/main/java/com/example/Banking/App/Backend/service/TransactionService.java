package com.example.Banking.App.Backend.service;

import com.example.Banking.App.Backend.dto.TransferRequest;
import com.example.Banking.App.Backend.entity.Transaction;
import com.example.Banking.App.Backend.entity.User;
import com.example.Banking.App.Backend.repository.TransactionRepository;
import com.example.Banking.App.Backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {


        private final UserRepository userRepository;
        private final TransactionRepository transactionRepository;

        @Transactional
        public String transferMoney(
                TransferRequest request) {

            User sender =
                    userRepository.findByAccountNumber(
                                    request.getSenderAccount())
                            .orElseThrow(
                                    () -> new RuntimeException("Sender Not Found"));

            User receiver =
                    userRepository.findByAccountNumber(
                                    request.getReceiverAccount())
                            .orElseThrow(
                                    () -> new RuntimeException("Receiver Not Found"));

            if (sender.getBalance() < request.getAmount()) {
                throw new RuntimeException(
                        "Insufficient Balance");
            }

            sender.setBalance(
                    sender.getBalance()
                            - request.getAmount());

            receiver.setBalance(
                    receiver.getBalance()
                            + request.getAmount());

            userRepository.save(sender);
            userRepository.save(receiver);

            Transaction transaction =
                    Transaction.builder()
                            .senderAccount(
                                    sender.getAccountNumber())
                            .receiverAccount(
                                    receiver.getAccountNumber())
                            .amount(
                                    request.getAmount())
                            .transactionDate(
                                    LocalDateTime.now())
                            .build();

            transactionRepository.save(
                    transaction);

            return "Transfer Successful";
        }

        public List<Transaction> history() {

            return transactionRepository.findAll();
        }
    }
