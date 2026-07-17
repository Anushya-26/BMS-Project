package com.springboot.bank.dto.response;

import com.springboot.bank.enums.EmployeeRole;

public record EmployeeResponseDto(

        long id,

        String name,

        String username,

        String email,

        String phoneNumber,

        String address,

        EmployeeRole employeeRole,

        Long branchId,

        String branchName

) {
}