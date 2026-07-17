package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.RepaymentResponseDto;
import com.springboot.bank.model.Repayment;

public class RepaymentResponseMapper {

    public static RepaymentResponseDto mapEntityToDto(Repayment repayment) {

        return new RepaymentResponseDto(

                repayment.getId(),

                repayment.getRepaymentMethod(),

                repayment.getDate(),

                repayment.getAmountDue(),

                repayment.getPaidDate(),

                repayment.getAmount_paid(),

                repayment.getStatus(),

                repayment.getLoanApplication().getId()

        );

    }

}