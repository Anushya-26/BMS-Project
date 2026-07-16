package com.springboot.bank.dto.request;

import com.springboot.bank.enums.RepaymentMethod;
import com.springboot.bank.enums.Status;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record RepaymentRegisterDto(

        @NotNull(message = "Repayment method is mandatory")
        RepaymentMethod repaymentMethod,

        @PositiveOrZero(message = "Amount due cannot be negative")
        double amountDue,

        @PositiveOrZero(message = "Amount paid cannot be negative")
        double amount_paid,

        @NotNull(message = "Status is mandatory")
        Status status,

        @NotNull(message = "Loan Application Id is mandatory")
        Long loanApplicationId
) {}