package com.springboot.bank.dto.response;

import com.springboot.bank.enums.KycsStatus;

import java.time.LocalDate;

public record CustomerResponseDto(

        long id,

        String name,

        String username,

        String email,

        String phoneNumber,

        String address,

        LocalDate dob,

        String occupation,

        String pan,

        String aathar,

        KycsStatus kycs

) {
}