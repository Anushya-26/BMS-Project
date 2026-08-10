package com.springboot.bank.controller;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.dto.request.CustomerUpdateDto;
import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/customer-register")
    public void registerCustomer(@Valid @RequestBody CustomerRegisterDto customerRegisterDto) {
        customerService.registerCustomer(customerRegisterDto);
    }
    @PostMapping("/register/{branchId}/{employeeId}")
    public void register(@Valid @RequestBody CustomerRegisterDto customerRegisterDto, @PathVariable long branchId, @PathVariable long employeeId) {
        customerService.register(customerRegisterDto, branchId, employeeId);
    }

    @GetMapping("/get/all/")
    public List<CustomerResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return customerService.getAll(page, size);
    }

    @GetMapping("/get-by-id/{id}")
    public CustomerResponseDto getById(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @GetMapping("/get-by-email/{email}")
    public CustomerResponseDto getByEmail(@PathVariable String email) {
        return customerService.getByEmail(email);
    }

    @GetMapping("/get-by-phone/{phoneNumber}")
    public CustomerResponseDto getByPhoneNumber(@PathVariable String phoneNumber) {
        return customerService.getByPhoneNumber(phoneNumber);
    }
    @GetMapping("/username/{username}")
    public CustomerResponseDto getByUsername(@PathVariable String username) {
        return customerService.getByUsername(username);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id, @Valid @RequestBody CustomerUpdateDto customerUpdateDto) {
        customerService.update(id, customerUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        customerService.delete(id);
    }

    @GetMapping("/get/account/{username}")
    public List<AccountResponseDto> getAccountByUsername(@PathVariable String username) {
        return customerService.getAccountByUsername(username);
    }
}
