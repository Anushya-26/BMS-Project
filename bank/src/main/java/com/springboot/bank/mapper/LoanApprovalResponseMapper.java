package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.LoanApprovalResponseDto;
import com.springboot.bank.model.LoanApproval;

public class LoanApprovalResponseMapper {

    public static LoanApprovalResponseDto mapEntityToDto(LoanApproval loanApproval) {

        return new LoanApprovalResponseDto(

                loanApproval.getId(),

                loanApproval.getSanctionAmount(),

                loanApproval.getInterest(),

                loanApproval.getApprovalDate(),

                loanApproval.getStatus(),

                loanApproval.getRemarks(),

                loanApproval.getLoanApplication().getId(),

                loanApproval.getAdmin().getId(),

                loanApproval.getAdmin().getUser().getUsername()
        );

    }

}