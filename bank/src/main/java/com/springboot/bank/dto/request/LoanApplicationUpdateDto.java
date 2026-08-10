package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record LoanApplicationUpdateDto(
        @Positive(message = "Loan amount should be greater than zero")
        double loanAmount,
        @NotBlank(message = "Purpose is mandatory")
        String purpose
) {
}
