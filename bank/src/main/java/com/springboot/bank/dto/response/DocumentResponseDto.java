package com.springboot.bank.dto.response;

import com.springboot.bank.enums.Status;

import java.time.Instant;

public record DocumentResponseDto(

        long id,

        String docType,

        String filePath,

        Instant uploadTime,

        Status status,

        Long loanApplicationId

) {
}