package com.springboot.bank.controller;

import com.springboot.bank.dto.request.EmployeeUpdateDto;
import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.dto.response.EmployeeStatDto;
import com.springboot.bank.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("/register/{adminId}/{branchId}")
    public void register(@Valid @RequestBody EmployeeRegisterDto employeeRegisterDto, @PathVariable long adminId, @PathVariable long branchId) {
        employeeService.register(employeeRegisterDto, adminId, branchId);
    }

    @GetMapping("get/all/")
    public List<EmployeeResponseDto> getAll( @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return employeeService.getAll(page, size);
    }
    @GetMapping("/username/{username}")
    public EmployeeResponseDto getByUsername(@PathVariable String username) {
        return employeeService.getByUsername(username);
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

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id, @Valid @RequestBody EmployeeUpdateDto employeeUpdateDto) {
        employeeService.update(id, employeeUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        employeeService.delete(id);
    }

    @GetMapping("/get/stats/{username}")
    public EmployeeStatDto getStats(@PathVariable String username) {
        return employeeService.getStats(username);
    }

    @GetMapping("/assigned-customer/{username}")
    public List<CustomerResponseDto> getAssignedCustomer(@PathVariable String username) {
        return employeeService.getAssignedCustomer(username);
    }
}
