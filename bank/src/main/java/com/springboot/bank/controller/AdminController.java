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

    @PostMapping("/add")
    public void register(@Valid @RequestBody AdminRegisterDto adminRegisterDto) {
        adminService.register(adminRegisterDto);
    }

}
