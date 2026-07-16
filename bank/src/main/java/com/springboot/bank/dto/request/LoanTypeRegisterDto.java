package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record LoanTypeRegisterDto(

        @NotBlank(message = "Loan type name is mandatory")
        String name,

        @Positive(message = "Interest rate should be greater than zero")
        double interest,

        @Positive(message = "Maximum amount should be greater than zero")
        double max_amount,

        @Positive(message = "Minimum amount should be greater than zero")
        double min_amount,

        @Positive(message = "Tensure should be greater than zero")
        int tensure
) {
}