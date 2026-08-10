package com.springboot.bank.controller;

import com.springboot.bank.dto.request.LoanTypeUpdateDto;
import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.dto.response.LoanTypeResponseDto;
import com.springboot.bank.service.LoanTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/loan-type/")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class LoanTypeController {
    private final LoanTypeService loanTypeService;
    /*
    {
        "name":"HOME_LOAN",
        "interest":8.5,
        "max_amount":5000000,
        "min_amount":100000,
        "tensure":240
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody LoanTypeRegisterDto loanTypeRegisterDto) {
        loanTypeService.register(loanTypeRegisterDto);
    }
    
    @GetMapping("/get/all/")
    public List<LoanTypeResponseDto> getAll(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {
        return loanTypeService.getAll(page, size);
    }
    
    @GetMapping("/{id}")
    public LoanTypeResponseDto getById(@PathVariable Long id) {
        return loanTypeService.getById(id);
    }
    
    @GetMapping("/name/{name}")
    public LoanTypeResponseDto getByName(@PathVariable String name) {
        return loanTypeService.getByName(name);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable long id, @Valid @RequestBody LoanTypeUpdateDto loanTypeUpdateDto) {
        loanTypeService.update(id, loanTypeUpdateDto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        loanTypeService.delete(id);
    }
}