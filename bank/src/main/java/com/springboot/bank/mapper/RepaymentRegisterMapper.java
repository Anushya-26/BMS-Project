package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.RepaymentRegisterDto;
import com.springboot.bank.model.Repayment;

import java.util.Date;

public class RepaymentRegisterMapper {

    public static Repayment mapDtoToEntity(RepaymentRegisterDto dto) {

        Repayment repayment = new Repayment();

        repayment.setRepaymentMethod(dto.repaymentMethod());
        repayment.setDate(new Date());
        repayment.setAmountDue(dto.amountDue());
        repayment.setAmount_paid(dto.amount_paid());
        repayment.setStatus(dto.status());

        return repayment;
    }

}