package com.springboot.bank.controller;

import com.springboot.bank.dto.request.VerificationRegisterDto;
import com.springboot.bank.service.VerificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/verification/")
@RequiredArgsConstructor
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

}