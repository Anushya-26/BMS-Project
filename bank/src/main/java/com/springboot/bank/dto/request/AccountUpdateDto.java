package com.springboot.bank.dto.request;

import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import jakarta.validation.constraints.NotNull;

public record AccountUpdateDto(
        @NotNull
        AccountType type,
        @NotNull
        Status status
) {
}
