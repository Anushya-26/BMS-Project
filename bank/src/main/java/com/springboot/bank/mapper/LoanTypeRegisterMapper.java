package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.model.LoanType;

public class LoanTypeRegisterMapper {

    public static LoanType mapDtoToEntity(LoanTypeRegisterDto dto) {

        LoanType loanType = new LoanType();

        loanType.setName(dto.name());
        loanType.setInterest(dto.interest());
        loanType.setMax_amount(dto.max_amount());
        loanType.setMin_amount(dto.min_amount());
        loanType.setTensure(dto.tensure());

        return loanType;
    }

}