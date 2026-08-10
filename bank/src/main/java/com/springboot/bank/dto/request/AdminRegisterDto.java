package com.springboot.bank.dto.request;

import com.springboot.bank.enums.AdminRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AdminRegisterDto(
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
        AdminRole adminRole
) {}
