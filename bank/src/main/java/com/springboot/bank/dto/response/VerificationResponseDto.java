package com.springboot.bank.dto.response;

import java.time.Instant;

public record VerificationResponseDto(

        long id,

        Instant date,

        String remarks,

        Long loanApplicationId,

        Long employeeId,

        String employeeName

) {
}