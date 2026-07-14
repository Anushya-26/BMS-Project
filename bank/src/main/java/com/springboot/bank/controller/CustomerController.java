package com.springboot.bank.controller;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bank/")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/register")
    public void register(@Valid @RequestBody CustomerRegisterDto customerRegisterDto) {
        customerService.register(customerRegisterDto);
    }


}
