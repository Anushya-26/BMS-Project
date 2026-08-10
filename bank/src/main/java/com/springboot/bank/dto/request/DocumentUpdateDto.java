package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;

public record DocumentUpdateDto(
        @NotBlank(message = "Document type is mandatory")
        String docType,

        @NotBlank(message = "File path is mandatory")
        String filePath,

        @NotBlank(message = "loanApplicationId is mandatory")
        long loanApplicationId
){
}
