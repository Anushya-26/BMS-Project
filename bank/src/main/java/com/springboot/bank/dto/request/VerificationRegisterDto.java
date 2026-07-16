package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VerificationRegisterDto(

        @NotBlank(message = "Remarks is mandatory")
        String remarks,

        @NotNull(message = "Loan Application Id is mandatory")
        Long loanApplicationId,

        @NotNull(message = "Employee Id is mandatory")
        Long employeeId
) {
}