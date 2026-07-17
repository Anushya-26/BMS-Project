package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.VerificationResponseDto;
import com.springboot.bank.model.Verification;

public class VerificationResponseMapper {

    public static VerificationResponseDto mapEntityToDto(Verification verification) {

        return new VerificationResponseDto(

                verification.getId(),

                verification.getDate(),

                verification.getRemarks(),

                verification.getLoanApplication().getId(),

                verification.getEmployee().getId(),

                verification.getEmployee().getUser().getUserName()
        );

    }

}