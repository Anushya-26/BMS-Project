package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.service.LoanTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan-type/")
@RequiredArgsConstructor
public class LoanTypeController {

    private final LoanTypeService loanTypeService;

    /*
    {
        "name":"HOME_LOAN",
        "interest":8.5,
        "max_amount":5000000,
        "min_amount":100000,
        "tensure":240
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanTypeRegisterDto loanTypeRegisterDto) {

        loanTypeService.register(loanTypeRegisterDto);

    }

}