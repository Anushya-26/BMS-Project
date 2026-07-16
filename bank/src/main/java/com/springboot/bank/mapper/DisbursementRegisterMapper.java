package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.DisbursementRegisterDto;
import com.springboot.bank.model.Disbursement;

public class DisbursementRegisterMapper {

    public static Disbursement mapDtoToEntity(DisbursementRegisterDto dto) {

        Disbursement disbursement = new Disbursement();

        disbursement.setAmount(dto.amount());
        disbursement.setPaymentMethod(dto.paymentMethod());

        return disbursement;
    }

}