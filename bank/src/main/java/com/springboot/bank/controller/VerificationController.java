package com.springboot.bank.controller;

import com.springboot.bank.dto.request.VerificationRegisterDto;
import com.springboot.bank.dto.response.VerificationResponseDto;
import com.springboot.bank.service.VerificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/verification/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class VerificationController {
    private final VerificationService verificationService;

    /*
    {
        "remarks":"All submitted documents have been verified successfully.",
        "loanApplicationId":1,
        "employeeId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody VerificationRegisterDto verificationRegisterDto) {
        verificationService.register(verificationRegisterDto);
    }

    @GetMapping("/all")
    public List<VerificationResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return verificationService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public VerificationResponseDto getById(@PathVariable Long id) {
        return verificationService.getById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<VerificationResponseDto> getByEmployee(
            @PathVariable Long employeeId) {
        return verificationService.getByEmployee(employeeId);
    }

    @GetMapping("/loan-application/{loanApplicationId}")
    public VerificationResponseDto getByLoanApplication(
            @PathVariable Long loanApplicationId) {
        return verificationService.getByLoanApplication(loanApplicationId);
    }
}