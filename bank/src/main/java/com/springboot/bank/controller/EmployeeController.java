package com.springboot.bank.controller;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/register/{branchId}/{adminId}")
    public void register(@Valid @RequestBody EmployeeRegisterDto employeeRegisterDto, @PathVariable long adminId, @PathVariable long branchId) {
        employeeService.register(employeeRegisterDto, adminId, branchId);
    }
}
