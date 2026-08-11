package com.springboot.bank.dto.request;

import com.springboot.bank.enums.AdminRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;


public record AdminRegisterDto(
        @NotBlank(message = "name is mandatory")
        String name,

        @NotBlank(message = "username is mandatory")
        String username,

        @NotBlank(message = "password is mandatory")
        String password,

        @Email(message = "Please enter a valid email address")
        @NotBlank(message = "email is mandatory")
        String email,

        @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be exactly 10 digits")
        @NotBlank(message = "phoneNumber is mandatory")
        String phoneNumber,
        @NotBlank(message = "address is mandatory")
        String address,
        AdminRole adminRole
) {}
