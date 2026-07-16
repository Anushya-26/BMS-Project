package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.service.LoanApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-application/")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    /*
    {
        "loanAmount":500000,
        "purpose":"Home Construction",
        "customerId":1,
        "loanTypeId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanApplicationRegisterDto loanApplicationRegisterDto) {

        loanApplicationService.register(loanApplicationRegisterDto);

    }

}