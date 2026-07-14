package com.springboot.bank.dto.request;

import com.springboot.bank.enums.KycsStatus;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.User;

import java.time.LocalDate;

public record CustomerRegisterDto(
        String username,
        String password,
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
