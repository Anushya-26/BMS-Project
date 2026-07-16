package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanApprovalRegisterDto;
import com.springboot.bank.service.LoanApprovalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-approval/")
@RequiredArgsConstructor
public class LoanApprovalController {

    private final LoanApprovalService loanApprovalService;

    /*
    {
        "sanctionAmount":450000,
        "interest":8.5,
        "status":"APPROVED",
        "remarks":"Loan approved after document verification",
        "loanApplicationId":1,
        "adminId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanApprovalRegisterDto loanApprovalRegisterDto) {

        loanApprovalService.register(loanApprovalRegisterDto);

    }

}