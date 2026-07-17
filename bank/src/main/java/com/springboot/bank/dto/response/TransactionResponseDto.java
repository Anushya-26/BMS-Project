package com.springboot.bank.dto.response;

import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;

import java.time.Instant;

public record TransactionResponseDto(

        long id,

        Instant transactionDate,

        double amount,

        TransactionType transactionType,

        TransactionMode transactionMode,

        String description,

        Long accountId

) {
}