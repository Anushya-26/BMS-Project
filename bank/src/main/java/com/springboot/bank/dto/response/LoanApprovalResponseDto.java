package com.springboot.bank.dto.response;

import com.springboot.bank.enums.Status;

import java.time.Instant;

public record LoanApprovalResponseDto(

        long id,

        double sanctionAmount,

        double interest,

        Instant approvalDate,

        Status status,

        String remarks,

        Long loanApplicationId,

        Long adminId,

        String adminUsername

) {
}