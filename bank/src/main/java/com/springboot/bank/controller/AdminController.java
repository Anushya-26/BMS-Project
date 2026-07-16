package com.springboot.bank.controller;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
