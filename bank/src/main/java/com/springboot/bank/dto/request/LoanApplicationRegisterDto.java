package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LoanApplicationRegisterDto(

        @Positive(message = "Loan amount should be greater than zero")
        double loanAmount,

        @NotBlank(message = "Purpose is mandatory")
        String purpose,

        @NotNull(message = "Customer Id is mandatory")
        Long customerId,

        @NotNull(message = "Loan Type Id is mandatory")
        Long loanTypeId
) {
}