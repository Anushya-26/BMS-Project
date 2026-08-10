package com.springboot.bank.dto.response;

public record EmployeeResponseDto(

        long id,

        String name,

        String username,

        String email,

        String phoneNumber,

        String address,

        String designation,

        Long branchId,

        String branchName

) {
}