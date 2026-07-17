package com.springboot.bank.dto.response;

public record BranchResponseDto(

        long id,

        String name,

        String location,

        String ifsc,

        String contact

) {
}