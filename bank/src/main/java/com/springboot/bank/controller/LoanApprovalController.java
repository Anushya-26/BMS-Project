package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanApprovalRegisterDto;
import com.springboot.bank.dto.response.LoanApprovalResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.service.LoanApprovalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loan-approval/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class LoanApprovalController {
    private final LoanApprovalService loanApprovalService;
    /*
    {
        "sanctionAmount":450000,
        "interest":8.5,
        "status":"APPROVED",
        "remarks":"Loan approved after document verification",
        "loanApplicationId":1,
        "adminId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanApprovalRegisterDto loanApprovalRegisterDto) {
        loanApprovalService.register(loanApprovalRegisterDto);
    }

    @GetMapping("/get/all/")
    public List<LoanApprovalResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return loanApprovalService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public LoanApprovalResponseDto getById(@PathVariable Long id) {
        return loanApprovalService.getById(id);
    }

    @GetMapping("/admin/{adminId}")
    public List<LoanApprovalResponseDto> getByAdmin(@PathVariable Long adminId) {
        return loanApprovalService.getByAdmin(adminId);
    }

    @GetMapping("/loan-application/{loanApplicationId}")
    public LoanApprovalResponseDto getByLoanApplication(@PathVariable Long loanApplicationId) {
        return loanApprovalService.getByLoanApplication(loanApplicationId);
    }

    @GetMapping("/status/{status}")
    public List<LoanApprovalResponseDto> getByStatus(@PathVariable Status status) {
        return loanApprovalService.getByStatus(status);
    }

    @GetMapping("/get/pending-approval/")
    public List<LoanApprovalResponseDto> getPendingApproval(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false,  defaultValue = "10") int size) {
        return loanApprovalService.getPendingApproval(page, size);
    }
    @GetMapping("/get/approved-loan/")
    public List<LoanApprovalResponseDto> getApprovedLoan(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false,  defaultValue = "10") int size) {
        return loanApprovalService.getApprovedLoan(page, size);
    }


}