package com.springboot.bank.dto.request;

import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransactionRegisterDto(

        @Positive(message = "Amount should be greater than zero")
        double amount,

        @NotNull(message = "Transaction type is mandatory")
        TransactionType transactionType,

        @NotNull(message = "Transaction mode is mandatory")
        TransactionMode transactionMode,

        @NotBlank(message = "Description is mandatory")
        String description,

        @NotNull(message = "Account Id is mandatory")
        Long accountId
) {
}
