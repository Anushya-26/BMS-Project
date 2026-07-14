package com.springboot.bank.dto.request;

import com.springboot.bank.enums.AdminRole;

public record AdminRegisterDto(
        String username,
        String password,
        String email,
        String phoneNumber,
        String address,
        AdminRole adminRole
) {}
