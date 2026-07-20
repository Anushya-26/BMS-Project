package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.LoanApplicationResponseDto;
import com.springboot.bank.model.LoanApplication;

public class LoanApplicationResponseMapper {

    public static LoanApplicationResponseDto mapEntityToDto(LoanApplication loanApplication) {

        return new LoanApplicationResponseDto(

                loanApplication.getId(),

                loanApplication.getDate(),

                loanApplication.getLoanAmount(),

                loanApplication.getPurpose(),

                loanApplication.getCustomer().getId(),

                loanApplication.getCustomer().getUser().getUsername(),

                loanApplication.getLoanType().getId(),

                loanApplication.getLoanType().getName()

        );

    }

}