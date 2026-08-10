package com.springboot.bank.dto.request;

import jakarta.validation.constraints.NotBlank;

public record BranchUpdateDto(
        @NotBlank(message = "name is mandatory")
        String name,
        @NotBlank(message = "location is mandatory")
        String location,
        @NotBlank(message = "contact is mandatory")
        String contact
) {
}
