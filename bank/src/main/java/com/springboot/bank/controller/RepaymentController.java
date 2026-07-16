package com.springboot.bank.controller;

import com.springboot.bank.dto.request.RepaymentRegisterDto;
import com.springboot.bank.service.RepaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/repayment/")
@RequiredArgsConstructor
public class RepaymentController {

    private final RepaymentService repaymentService;

    /*
    {
        "repaymentMethod":"ONLINE",
        "amountDue":15000,
        "amount_paid":15000,
        "status":"COMPLETED",
        "loanApplicationId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody RepaymentRegisterDto repaymentRegisterDto) {

        repaymentService.register(repaymentRegisterDto);

    }

}