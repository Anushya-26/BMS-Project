package com.springboot.bank.dto.response;

import com.springboot.bank.enums.RepaymentMethod;
import com.springboot.bank.enums.Status;

import java.time.Instant;
import java.util.Date;

public record RepaymentResponseDto(

        long id,

        RepaymentMethod repaymentMethod,

        Date date,

        double amountDue,

        Instant paidDate,

        double amount_paid,

        Status status,

        Long loanApplicationId

) {
}