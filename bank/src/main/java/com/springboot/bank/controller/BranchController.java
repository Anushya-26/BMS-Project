package com.springboot.bank.controller;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.service.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/branch")
@RequiredArgsConstructor
public class BranchController {
    private final BranchService branchService;

    @PostMapping("/add")
    public void register(@Valid @RequestBody BranchRegisterDto branchRegisterDto) {
        branchService.register(branchRegisterDto);
    }
}
