package com.springboot.bank.dto.response;

public record LoanTypeResponseDto(

        long id,

        String name,

        double interest,

        double max_amount,

        double min_amount,

        int tensure

) {
}