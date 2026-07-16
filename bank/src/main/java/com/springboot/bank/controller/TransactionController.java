package com.springboot.bank.controller;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transaction/")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    /*
    {
        "amount":5000,
        "transactionType":"DEPOSIT",
        "transactionMode":"ONLINE",
        "description":"Salary credited",
        "accountId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody TransactionRegisterDto transactionRegisterDto) {

        transactionService.register(transactionRegisterDto);

    }

}