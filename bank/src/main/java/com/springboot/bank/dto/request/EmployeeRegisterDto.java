package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeRegisterDto (
        @NotBlank(message = "name is mandatory")
        String name,
        @NotBlank(message = "username is mandatory")
        String username,
        @NotBlank(message = "password is mandatory")
        String password,
        @NotBlank(message = "email is mandatory")
        String email,
        @NotBlank(message = "phoneNumber is mandatory")
        String phoneNumber,
        @NotBlank(message = "address is mandatory")
        String address,
        @NotBlank(message = "department is mandatory")
        String department,
        @NotBlank(message = "designation is mandatory")
        String designation,
        @NotNull(message = "salary is mandatory")
        Double salary
){}
