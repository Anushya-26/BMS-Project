package com.springboot.bank.dto.request;

import java.time.LocalDate;

public record CustomerUpdateDto(
        String name,
        String occupation,
        String email,
        String phoneNumber,
        String address,
        LocalDate dob
) {
}