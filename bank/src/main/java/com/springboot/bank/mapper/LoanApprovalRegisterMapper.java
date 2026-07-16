package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.LoanApprovalRegisterDto;
import com.springboot.bank.model.LoanApproval;

public class LoanApprovalRegisterMapper {

    public static LoanApproval mapDtoToEntity(LoanApprovalRegisterDto dto) {

        LoanApproval loanApproval = new LoanApproval();

        loanApproval.setSanctionAmount(dto.sanctionAmount());
        loanApproval.setInterest(dto.interest());
        loanApproval.setStatus(dto.status());
        loanApproval.setRemarks(dto.remarks());

        return loanApproval;
    }

}