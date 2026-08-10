package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BranchRegisterDto(
        @NotBlank(message = "name is mandatory")
        String name,
        @NotBlank(message = "location is mandatory")
        String location,
        @NotBlank(message = "ifsc is mandatory")
        String ifsc,
        @NotBlank(message = "contact is mandatory")
        String contact
) {}
