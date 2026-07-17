package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.DisbursementResponseDto;
import com.springboot.bank.model.Disbursement;

public class DisbursementResponseMapper {

    public static DisbursementResponseDto mapEntityToDto(Disbursement disbursement) {

        return new DisbursementResponseDto(

                disbursement.getId(),

                disbursement.getDate(),

                disbursement.getAmount(),

                disbursement.getPaymentMethod(),

                disbursement.getLoanApproval().getId()

        );

    }

}