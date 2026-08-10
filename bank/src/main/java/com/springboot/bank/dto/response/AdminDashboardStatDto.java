package com.springboot.bank.dto.response;

public record AdminDashboardStatDto(
          long totalCustomers,
          long totalEmployees,
          long totalAccounts,
          long totalBranches 
) {
}
