package com.springboot.bank.controller;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.dto.request.BranchUpdateDto;
import com.springboot.bank.dto.response.BranchResponseDto;
import com.springboot.bank.service.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branch")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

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

    @GetMapping("/get/all/")
    public List<BranchResponseDto> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return branchService.getAll(page, size);
    }

    @GetMapping("/{id}")
    public BranchResponseDto getById(@PathVariable long id) {
        return branchService.getById(id);
    }

    @GetMapping("/ifsc/{ifsc}")
    public BranchResponseDto getByIfsc(@PathVariable String ifsc) {
        return branchService.getByIfsc(ifsc);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id, @Valid @RequestBody BranchUpdateDto branchUpdateDto) {
        branchService.update(id, branchUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        branchService.delete(id);
    }
}
