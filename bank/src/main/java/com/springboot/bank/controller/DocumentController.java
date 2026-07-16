package com.springboot.bank.controller;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.service.DocumentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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

}