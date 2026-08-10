package com.springboot.bank.service;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.dto.request.DocumentUpdateDto;
import com.springboot.bank.mapper.DocumentRegisterMapper;
import com.springboot.bank.model.Document;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.repository.DocumentRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.springboot.bank.dto.response.DocumentResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.DocumentResponseMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final LoanApplicationRepository loanApplicationRepository;
    private final String invalidMsg = "Document id is invalid";


    public void register(@Valid DocumentRegisterDto documentRegisterDto) {
        LoanApplication loanApplication = loanApplicationRepository
                .findById(documentRegisterDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found"));
        Document document = DocumentRegisterMapper.mapDtoToEntity(documentRegisterDto);
        document.setLoanApplication(loanApplication);
        documentRepository.save(document);
    }

    public List<DocumentResponseDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Document> list = documentRepository.findAll(pageable).getContent();
        return list
                .stream()
                .map(DocumentResponseMapper::mapEntityToDto)
                .toList();
    }

    public DocumentResponseDto getById(long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException(invalidMsg));
        return DocumentResponseMapper.mapEntityToDto(document);
    }

    public List<DocumentResponseDto> getByLoanApplication(Long loanApplicationId) {
        return documentRepository.findByLoanApplicationId(loanApplicationId)
                .stream()
                .map(DocumentResponseMapper::mapEntityToDto)
                .toList();
    }

    public List<DocumentResponseDto> getByStatus(Status status) {
        return documentRepository.findByStatus(status)
                .stream()
                .map(DocumentResponseMapper::mapEntityToDto)
                .toList();
    }

    public void update(long id, @Valid DocumentUpdateDto documentUpdateDto) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException(invalidMsg));
        LoanApplication loanApplication  = loanApplicationRepository.findById(documentUpdateDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found."));
        document.setDocType(documentUpdateDto.docType());
        document.setFilePath(documentUpdateDto.filePath());
        document.setLoanApplication(loanApplication);
    }


    public void delete(long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException(invalidMsg));
        documentRepository.delete(document);
    }

    public List<DocumentResponseDto> getPendingVerification() {
        List<Document> list = documentRepository.findByStatus(Status.PROCESSING);
        return list.stream()
                .map(DocumentResponseMapper :: mapEntityToDto)
                .toList();
    }
}