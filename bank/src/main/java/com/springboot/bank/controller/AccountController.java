package com.springboot.bank.controller;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account/")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    /*
    {
        "type":"SAVINGS",
        "balance":5000,
        "status":"ACTIVE",
        "customerId":1,
        "branchId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody AccountRegisterDto accountRegisterDto) {

        accountService.register(accountRegisterDto);

    }

}