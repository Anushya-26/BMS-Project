package com.springboot.bank.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmployeeUpdateDto(
        @NotBlank(message = "name is mandatory")
        String name,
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
        @DecimalMin(value = "1.0", message = "salary must be greater than 0")
        @NotNull(message = "salary is mandatory")
        Double salary
) {
}
