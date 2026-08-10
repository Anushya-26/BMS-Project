package com.springboot.bank.dto.response;

public record AdminFinancialStatDto(
        Long totalLoans,
        Long pendingLoans,
        Long monthlyTransactions,
        Long approvedLoans
) {
}
