package com.springboot.bank.controller;

import com.springboot.bank.dto.request.DisbursementRegisterDto;
import com.springboot.bank.service.DisbursementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/disbursement/")
@RequiredArgsConstructor
public class DisbursementController {

    private final DisbursementService disbursementService;

    /*
    {
        "amount":450000,
        "paymentMethod":"BANK_TRANSFER",
        "loanApprovalId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody DisbursementRegisterDto disbursementRegisterDto) {

        disbursementService.register(disbursementRegisterDto);

    }

}