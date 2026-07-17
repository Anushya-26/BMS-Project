package com.springboot.bank.dto.response;

import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;

import java.time.Instant;

public record AccountResponseDto(

        long id,

        AccountType type,

        double balance,

        Instant openDate,

        Status status,

        Long customerId,

        String customerName,

        Long branchId,

        String branchName

) {}