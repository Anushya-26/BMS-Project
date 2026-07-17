package com.springboot.bank.dto.response;

import java.util.Date;

public record LoanApplicationResponseDto(

        long id,

        Date date,

        double loanAmount,

        String purpose,

        Long customerId,

        String customerName,

        Long loanTypeId,

        String loanTypeName

) {
}