package com.springboot.bank.controller;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.dto.response.DocumentResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.service.DocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/document/")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    /*
    {
        "docType":"AADHAR_CARD",
        "filePath":"C:/uploads/aadhar.pdf",
        "status":"PENDING",
        "loanApplicationId":1
    }
    */

    @PostMapping("/register")
    public void register(@Valid @RequestBody DocumentRegisterDto documentRegisterDto) {

        documentService.register(documentRegisterDto);

    }

    @GetMapping("/all")
    public List<DocumentResponseDto> getAll(

            @RequestParam(defaultValue = "0") Integer page,

            @RequestParam(defaultValue = "5") Integer size

    ) {

        return documentService.getAll(page, size);

    }
    @GetMapping("/{id}")
    public DocumentResponseDto getById(@PathVariable Long id) {

        return documentService.getById(id);

    }
    @GetMapping("/loan-application/{loanApplicationId}")
    public List<DocumentResponseDto> getByLoanApplication(
            @PathVariable Long loanApplicationId) {

        return documentService.getByLoanApplication(loanApplicationId);

    }
    @GetMapping("/status/{status}")
    public List<DocumentResponseDto> getByStatus(
            @PathVariable Status status) {

        return documentService.getByStatus(status);

    }
}