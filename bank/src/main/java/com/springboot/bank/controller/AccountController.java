package com.springboot.bank.controller;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.dto.request.AccountUpdateDto;
import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import com.springboot.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/get/all/")
    public List<AccountResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {

        return accountService.getAll(page, size);
    }

    @GetMapping("/get/by-id/{id}")
    public AccountResponseDto getById(@PathVariable Long id) {
        return accountService.getById(id);
    }

    @GetMapping("/get/by-customer-id/{customerId}")
    public List<AccountResponseDto> getByCustomer(@PathVariable Long customerId) {
        return accountService.getByCustomer(customerId);
    }

    @GetMapping("/get/status/{status}")
    public List<AccountResponseDto> getByStatus(@PathVariable Status status) {
        return accountService.getByStatus(status);
    }

    @GetMapping("/get/by-account-type/{accountType}")
    public List<AccountResponseDto> getByType(@PathVariable AccountType accountType) {
        return accountService.getByType(accountType);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody AccountUpdateDto accountUpdateDto) {
        accountService.update(id, accountUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        accountService.delete(id);
    }

}