package com.springboot.bank.dto.request;

import jakarta.validation.constraints.*;

public record EmployeeRegisterDto (
        @NotBlank(message = "name is mandatory")
        String name,
        @NotBlank(message = "username is mandatory")
        String username,
        @NotBlank(message = "password is mandatory")
        String password,
        @Email(message = "Enter a valid email")
        @NotBlank(message = "email is mandatory")
        String email,
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
        @NotBlank(message = "phone number is mandatory")
        String phoneNumber,
        @NotBlank(message = "address is mandatory")
        String address,
        @NotBlank(message = "department is mandatory")
        String department,
        @NotBlank(message = "designation is mandatory")
        String designation,
        @Positive(message = "Salary must be greater than 0")
        @NotNull(message = "salary is mandatory")
        Double salary
){}
