package com.springboot.bank.dto.request;

import com.springboot.bank.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LoanApprovalRegisterDto(

        @Positive(message = "Sanction amount should be greater than zero")
        double sanctionAmount,

        @Positive(message = "Interest should be greater than zero")
        double interest,

        @NotNull(message = "Status is mandatory")
        Status status,

        @NotBlank(message = "Remarks is mandatory")
        String remarks,

        @NotNull(message = "Loan Application Id is mandatory")
        Long loanApplicationId,

        @NotNull(message = "Admin Id is mandatory")
        Long adminId
) {
}