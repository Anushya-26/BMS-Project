package com.springboot.bank.dto.request;

import com.springboot.bank.enums.DisbursePaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DisbursementRegisterDto(

        @Positive(message = "Amount should be greater than zero")
        double amount,

        @NotNull(message = "Payment method is mandatory")
        DisbursePaymentMethod paymentMethod,

        @NotNull(message = "Loan Approval Id is mandatory")
        Long loanApprovalId
) {
}