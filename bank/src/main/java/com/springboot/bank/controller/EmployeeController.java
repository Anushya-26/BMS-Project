package com.springboot.bank.controller;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/register/{branchId}/{adminId}")
    public void register(@Valid @RequestBody EmployeeRegisterDto employeeRegisterDto, @PathVariable long adminId, @PathVariable long branchId) {
        employeeService.register(employeeRegisterDto, adminId, branchId);
    }

    @GetMapping("/all")
    public List<EmployeeResponseDto> getAll( @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return employeeService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public EmployeeResponseDto getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @GetMapping("/branch/{branchId}")
    public List<EmployeeResponseDto> getByBranch(
            @PathVariable Long branchId) {
        return employeeService.getByBranch(branchId);

    }
}
