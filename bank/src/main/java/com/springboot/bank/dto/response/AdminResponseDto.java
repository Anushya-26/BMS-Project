package com.springboot.bank.dto.response;

import com.springboot.bank.enums.AdminRole;

public record AdminResponseDto(

        long id,

        String name,

        String username,

        String email,

        String phoneNumber,

        String address,

        AdminRole adminRole

) {}