package com.springboot.bank.controller;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.dto.response.AdminResponseDto;
import com.springboot.bank.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    /*
    {
        "username" : "hradmin01",
            "password" : "HumRes@123",
            "email" : "hradmin01@maverickbank.com",
            "phoneNumber" : "9876543212",
            "address" : "Maverick Bank Corporate Office, Hyderabad, Telangana",
            "adminRole" : "HR_ADMINISTRATOR"
    }
    */
    @PostMapping("/register")
    public void register(@Valid @RequestBody AdminRegisterDto adminRegisterDto) {
        adminService.register(adminRegisterDto);
    }

    @GetMapping("/all")
    public List<AdminResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {

        return adminService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public AdminResponseDto getById(@PathVariable Long id) {

        return adminService.getById(id);
    }

    @GetMapping("/username/{username}")
    public AdminResponseDto getByUsername(@PathVariable String username) {

        return adminService.getByUsername(username);
    }

}
