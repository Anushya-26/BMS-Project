package com.springboot.bank.dto.request;

import com.springboot.bank.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DocumentRegisterDto(

        @NotBlank(message = "Document type is mandatory")
        String docType,

        @NotBlank(message = "File path is mandatory")
        String filePath,

        @NotNull(message = "Status is mandatory")
        Status status,

        @NotNull(message = "Loan Application Id is mandatory")
        Long loanApplicationId
) {
}