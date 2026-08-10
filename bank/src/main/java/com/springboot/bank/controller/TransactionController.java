package com.springboot.bank.controller;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.dto.response.TransactionResponseDto;
import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import com.springboot.bank.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/get/all/")
    public List<TransactionResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return transactionService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public TransactionResponseDto getById(@PathVariable Long id) {
        return transactionService.getById(id);
    }

    @GetMapping("/account/{accountId}")
    public List<TransactionResponseDto> getByAccount(
            @PathVariable Long accountId) {
        return transactionService.getByAccount(accountId);
    }

    @GetMapping("/type/{transactionType}")
    public List<TransactionResponseDto> getByType(
            @PathVariable TransactionType transactionType) {
        return transactionService.getByType(transactionType);
    }

    @GetMapping("/mode/{transactionMode}")
    public List<TransactionResponseDto> getByMode(
            @PathVariable TransactionMode transactionMode) {
        return transactionService.getByMode(transactionMode);
    }

    @GetMapping("/get/transaction/{username}")
    public List<TransactionResponseDto> getTransactionByUsername(@PathVariable String username) {
        return transactionService.getTransactionByUsername(username);
    }
    @GetMapping("/get/recent-transaction/{username}")
    public List<TransactionResponseDto> getRecentTransaction(@PathVariable String username) {
        return transactionService.getRecentTransaction(username);
    }

    @GetMapping("/get-transaction/month")
    public List<TransactionResponseDto> getMonthlyTransactions(
            @RequestParam int month,
            @RequestParam int year
    ) {
        return transactionService.getTransactionsByMonthAndYear(month, year);
    }
}