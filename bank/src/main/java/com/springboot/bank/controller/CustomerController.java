package com.springboot.bank.controller;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bank/")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/register/{branchId}/{employeeId}")
    public void register(@Valid @RequestBody CustomerRegisterDto customerRegisterDto, @PathVariable long branchId, @PathVariable long employeeId) {
        customerService.register(customerRegisterDto, branchId, employeeId);
    }


}
