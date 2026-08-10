package com.springboot.bank.dto.response;

public record EmployeeStatDto(
        long assignedCustomers,
        long pendingApplications,
        long pendingVerifications,
        long approvedLoans
) {
}
