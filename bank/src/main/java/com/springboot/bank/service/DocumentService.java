package com.springboot.bank.service;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.mapper.DocumentRegisterMapper;
import com.springboot.bank.model.Document;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.repository.DocumentRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final LoanApplicationRepository loanApplicationRepository;

    public void register(@Valid DocumentRegisterDto documentRegisterDto) {

        LoanApplication loanApplication = loanApplicationRepository
                .findById(documentRegisterDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found"));

        Document document = DocumentRegisterMapper.mapDtoToEntity(documentRegisterDto);

        document.setLoanApplication(loanApplication);

        documentRepository.save(document);
    }

}