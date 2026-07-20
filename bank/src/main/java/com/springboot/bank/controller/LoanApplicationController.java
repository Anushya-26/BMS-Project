package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.dto.response.LoanApplicationResponseDto;
import com.springboot.bank.service.LoanApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loan-application/")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    /*
    {
        "loanAmount":500000,
        "purpose":"Home Construction",
        "customerId":1,
        "loanTypeId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanApplicationRegisterDto loanApplicationRegisterDto) {

        loanApplicationService.register(loanApplicationRegisterDto);

    }
    @GetMapping("/get/all")
    public List<LoanApplicationResponseDto> getAll(

            @RequestParam(defaultValue = "0") Integer page,

            @RequestParam(defaultValue = "5") Integer size

    ) {

        return loanApplicationService.getAll(page, size);

    }
    @GetMapping("/get/-by-id/{id}")
    public LoanApplicationResponseDto getById(@PathVariable Long id) {

        return loanApplicationService.getById(id);

    }
    @GetMapping("/get/by-customer-id/{customerId}")
    public List<LoanApplicationResponseDto> getByCustomer(
            @PathVariable Long customerId) {

        return loanApplicationService.getByCustomer(customerId);

    }
    @GetMapping("/loan-type/{loanTypeId}")
    public List<LoanApplicationResponseDto> getByLoanType(
            @PathVariable Long loanTypeId) {

        return loanApplicationService.getByLoanType(loanTypeId);

    }

    @GetMapping("/get/unassigned")
    public List<LoanApplicationResponseDto> getEmployeeUnassignedLoan(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size) {
        return loanApplicationService.getEmployeeUnassignedLoan(page,size);
    }

}