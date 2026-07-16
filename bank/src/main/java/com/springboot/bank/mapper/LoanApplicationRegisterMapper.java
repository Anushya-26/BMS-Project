package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.model.LoanApplication;

import java.util.Date;

public class LoanApplicationRegisterMapper {

    public static LoanApplication mapDtoToEntity(LoanApplicationRegisterDto dto) {

        LoanApplication loanApplication = new LoanApplication();

        loanApplication.setDate(new Date());
        loanApplication.setLoanAmount(dto.loanAmount());
        loanApplication.setPurpose(dto.purpose());

        return loanApplication;
    }

}