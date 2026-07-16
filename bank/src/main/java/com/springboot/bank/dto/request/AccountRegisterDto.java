package com.springboot.bank.dto.request;

import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record AccountRegisterDto(

        @NotNull(message = "Account type is mandatory")
        AccountType type,

        @PositiveOrZero(message = "Balance cannot be negative")
        double balance,

        @NotNull(message = "Status is mandatory")
        Status status,

        @NotNull(message = "Customer Id is mandatory")
        Long customerId,

        @NotNull(message = "Branch Id is mandatory")
        Long branchId
) {}