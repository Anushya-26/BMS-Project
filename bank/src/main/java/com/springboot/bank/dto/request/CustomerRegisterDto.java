package com.springboot.bank.dto.request;

import com.springboot.bank.enums.KycsStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record CustomerRegisterDto(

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

        @NotNull(message = "Date of birth is mandatory")
        LocalDate dob,

        @NotBlank(message = "Occupation is mandatory")
        String occupation,

        @NotBlank(message = "PAN is mandatory")
        String pan,

        @NotBlank(message = "Aadhaar number is mandatory")
        String aathar,

        @NotNull(message = "KYC status is mandatory")
        KycsStatus kycs

) {
}