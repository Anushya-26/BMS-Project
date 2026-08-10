package com.springboot.bank.dto.response;

public record TokenDto(
        String token,
        String expiration,
        String role,
        String name
) {}