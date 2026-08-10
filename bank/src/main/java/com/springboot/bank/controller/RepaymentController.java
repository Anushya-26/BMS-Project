package com.springboot.bank.controller;

import com.springboot.bank.dto.request.RepaymentRegisterDto;
import com.springboot.bank.dto.response.RepaymentResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.service.RepaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/repayment/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/all")
    public List<RepaymentResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return repaymentService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public RepaymentResponseDto getById(@PathVariable Long id) {
        return repaymentService.getById(id);
    }

    @GetMapping("/loan-application/{loanApplicationId}")
    public List<RepaymentResponseDto> getByLoanApplication(
            @PathVariable Long loanApplicationId) {
        return repaymentService.getByLoanApplication(loanApplicationId);
    }

    @GetMapping("/status/{status}")
    public List<RepaymentResponseDto> getByStatus(
            @PathVariable Status status) {
        return repaymentService.getByStatus(status);
    }
}