package com.springboot.bank.controller;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.dto.response.BranchResponseDto;
import com.springboot.bank.service.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branch")
@RequiredArgsConstructor
public class BranchController {
    private final BranchService branchService;

    /*
     {
    "name": "Kochi Branch",
    "location": "MG Road, Kochi, Kerala",
    "ifsc": "MVBK0001005",
    "contact": "04842345678"
  }
     */
    @PostMapping("/register")
    public void register(@Valid @RequestBody BranchRegisterDto branchRegisterDto) {
        branchService.register(branchRegisterDto);
    }

    @GetMapping("/all")
    public List<BranchResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return branchService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public BranchResponseDto getById(@PathVariable Long id) {
        return branchService.getById(id);
    }

    @GetMapping("/ifsc/{ifsc}")
    public BranchResponseDto getByIfsc(@PathVariable String ifsc) {
        return branchService.getByIfsc(ifsc);
    }
}
