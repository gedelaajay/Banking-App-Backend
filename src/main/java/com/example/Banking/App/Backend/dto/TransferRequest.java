package com.example.Banking.App.Backend.dto;

import lombok.Data;

@Data
public class TransferRequest {

    private String senderAccount;

    private String receiverAccount;

    private Double amount;


}
