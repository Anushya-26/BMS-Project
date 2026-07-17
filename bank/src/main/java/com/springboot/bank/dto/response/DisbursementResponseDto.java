package com.springboot.bank.dto.response;

import com.springboot.bank.enums.DisbursePaymentMethod;

import java.time.Instant;

public record DisbursementResponseDto(

        long id,

        Instant date,

        double amount,

        DisbursePaymentMethod paymentMethod,

        Long loanApprovalId

) {
}