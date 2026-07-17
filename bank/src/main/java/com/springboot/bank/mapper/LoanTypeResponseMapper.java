package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.LoanTypeResponseDto;
import com.springboot.bank.model.LoanType;

public class LoanTypeResponseMapper {

    public static LoanTypeResponseDto mapEntityToDto(LoanType loanType) {

        return new LoanTypeResponseDto(

                loanType.getId(),

                loanType.getName(),

                loanType.getInterest(),

                loanType.getMax_amount(),

                loanType.getMin_amount(),

                loanType.getTensure()

        );

    }

}