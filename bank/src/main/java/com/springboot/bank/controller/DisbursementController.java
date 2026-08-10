package com.springboot.bank.controller;

import com.springboot.bank.dto.request.CustomerUpdateDto;
import com.springboot.bank.dto.request.DisbursementRegisterDto;
import com.springboot.bank.dto.response.DisbursementResponseDto;
import com.springboot.bank.service.DisbursementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disbursement/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/all")
    public List<DisbursementResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return disbursementService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public DisbursementResponseDto getById(@PathVariable Long id) {
        return disbursementService.getById(id);
    }

    @GetMapping("/loan-approval/{loanApprovalId}")
    public DisbursementResponseDto getByLoanApproval(@PathVariable Long loanApprovalId) {
        return disbursementService.getByLoanApproval(loanApprovalId);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        disbursementService.delete(id);
    }

}