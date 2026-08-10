package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanApplicationUpdateDto;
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
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/get/all/")
    public List<LoanApplicationResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return loanApplicationService.getAll(page, size);
    }
    
    @GetMapping("/get/-by-id/{id}")
    public LoanApplicationResponseDto getById(@PathVariable Long id) {
        return loanApplicationService.getById(id);
    }

    @GetMapping("/get/by-customer-id/{customerId}")
    public List<LoanApplicationResponseDto> getByCustomer(@PathVariable Long customerId) {
        return loanApplicationService.getByCustomer(customerId);
    }
    
    @GetMapping("/loan-type/{loanTypeId}")
    public List<LoanApplicationResponseDto> getByLoanType(@PathVariable Long loanTypeId) {
        return loanApplicationService.getByLoanType(loanTypeId);
    }



    @PutMapping("/update/{id}")
    public void update(@PathVariable long id, @Valid @RequestBody LoanApplicationUpdateDto loanApplicationUpdateDto) {
        loanApplicationService.update(id, loanApplicationUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        loanApplicationService.delete(id);
    }

    @GetMapping("/get-by-username/{username}")
    public List<LoanApplicationResponseDto> getByUsername(@PathVariable String username) {
        return loanApplicationService.getByUsername(username);
    }

    @PutMapping("/approval/{id}")
    public void updateApproval(@PathVariable long id) {
        loanApplicationService.updateApproval(id);
    }
}