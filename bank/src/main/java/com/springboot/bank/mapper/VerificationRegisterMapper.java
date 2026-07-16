package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.VerificationRegisterDto;
import com.springboot.bank.model.Verification;

public class VerificationRegisterMapper {

    public static Verification mapDtoToEntity(VerificationRegisterDto dto) {

        Verification verification = new Verification();

        verification.setRemarks(dto.remarks());

        return verification;
    }

}