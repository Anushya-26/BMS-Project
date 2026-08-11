package com.springboot.bank.service;

import com.springboot.bank.dto.request.DocumentRegisterDto;
import com.springboot.bank.dto.response.DocumentResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.DocumentResponseMapper;
import com.springboot.bank.model.Document;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.repository.DocumentRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DocumentServiceTest {

    @InjectMocks
    private DocumentService documentService;

    @Mock
    private DocumentRepository documentRepository;

    @Mock
    private LoanApplicationRepository loanApplicationRepository;

    private Document document1;
    private Document document2;
    private Document document3;

    private LoanApplication loanApplication1;
    private LoanApplication loanApplication2;

    @BeforeEach
    public void init() {

        loanApplication1 = new LoanApplication();
        loanApplication1.setId(1L);
        loanApplication1.setLoanAmount(100000.0);
        loanApplication1.setPurpose("Home Loan");

        loanApplication2 = new LoanApplication();
        loanApplication2.setId(2L);
        loanApplication2.setLoanAmount(200000.0);
        loanApplication2.setPurpose("Education Loan");

        document1 = new Document();
        document1.setId(1L);
        document1.setDocType("Identity Proof");
        document1.setFilePath("/documents/aadhar.pdf");
        document1.setStatus(Status.PROCESSING);
        document1.setLoanApplication(loanApplication1);

        document2 = new Document();
        document2.setId(2L);
        document2.setDocType("Address Proof");
        document2.setFilePath("/documents/address.pdf");
        document2.setStatus(Status.SUCCESS);
        document2.setLoanApplication(loanApplication1);

        document3 = new Document();
        document3.setId(3L);
        document3.setDocType("Income Proof");
        document3.setFilePath("/documents/income.pdf");
        document3.setStatus(Status.PROCESSING);
        document3.setLoanApplication(loanApplication2);
    }

    @Test
    public void registerTest() {

        DocumentRegisterDto documentRegisterDto =
                new DocumentRegisterDto(
                        "Identity Proof",
                        "/documents/aadhar.pdf",
                        Status.PROCESSING,
                        1L
                );

        when(loanApplicationRepository.findById(1L))
                .thenReturn(Optional.of(loanApplication1));

        documentService.register(documentRegisterDto);

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(1L);

        verify(
                documentRepository,
                times(1)
        ).save(any(Document.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        Page<Document> pageDocument =
                new PageImpl<>(
                        List.of(document1, document2)
                );

        when(documentRepository.findAll(pageable1))
                .thenReturn(pageDocument);

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        pageDocument =
                new PageImpl<>(
                        List.of(
                                document1,
                                document2,
                                document3
                        )
                );

        when(documentRepository.findAll(pageable2))
                .thenReturn(pageDocument);

        Assertions.assertEquals(
                2,
                documentService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                documentService.getAll(0, 3).size()
        );

        verify(
                documentRepository,
                times(1)
        ).findAll(pageable1);

        verify(
                documentRepository,
                times(1)
        ).findAll(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(documentRepository.findById(1L))
                .thenReturn(Optional.of(document1));

        DocumentResponseDto documentResponseDto =
                DocumentResponseMapper.mapEntityToDto(document1);

        Assertions.assertEquals(
                documentResponseDto,
                documentService.getById(1L)
        );

        verify(
                documentRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(documentRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Document id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> documentService.getById(10L)
                ).getMessage()
        );

        verify(
                documentRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(documentRepository.findById(1L))
                .thenReturn(Optional.of(document1));

        documentService.delete(1L);

        verify(
                documentRepository,
                times(1)
        ).findById(1L);

        verify(
                documentRepository,
                times(1)
        ).delete(document1);
    }

    @Test
    public void deleteTestNotFound() {

        when(documentRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Document id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> documentService.delete(10L)
                ).getMessage()
        );

        verify(
                documentRepository,
                times(1)
        ).findById(10L);

        verify(
                documentRepository,
                never()
        ).delete(any(Document.class));
    }
}