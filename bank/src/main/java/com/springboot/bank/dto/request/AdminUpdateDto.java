package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AdminUpdateDto(
        @NotBlank(message = "name is mandatory")
        String name,

        @NotBlank(message = "email is mandatory")
        String email,

        @NotBlank(message = "phoneNumber is mandatory")
        String phoneNumber,

        @NotBlank(message = "address is mandatory")
        String address
) {
}
