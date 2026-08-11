package com.springboot.bank.service;

import com.springboot.bank.dto.request.DisbursementRegisterDto;
import com.springboot.bank.dto.response.DisbursementResponseDto;
import com.springboot.bank.enums.DisbursePaymentMethod;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.DisbursementResponseMapper;
import com.springboot.bank.model.Disbursement;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.repository.DisbursementRepository;
import com.springboot.bank.repository.LoanApprovalRepository;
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
public class DisbursementServiceTest {

    @InjectMocks
    private DisbursementService disbursementService;

    @Mock
    private DisbursementRepository disbursementRepository;

    @Mock
    private LoanApprovalRepository loanApprovalRepository;

    private Disbursement disbursement1;
    private Disbursement disbursement2;
    private Disbursement disbursement3;

    private LoanApproval loanApproval1;
    private LoanApproval loanApproval2;

    @BeforeEach
    public void init() {

        loanApproval1 = new LoanApproval();
        loanApproval1.setId(1L);
        loanApproval1.setSanctionAmount(100000.0);
        loanApproval1.setInterest(8.5);

        loanApproval2 = new LoanApproval();
        loanApproval2.setId(2L);
        loanApproval2.setSanctionAmount(200000.0);
        loanApproval2.setInterest(9.0);

        disbursement1 = new Disbursement();
        disbursement1.setId(1L);
        disbursement1.setAmount(50000.0);
        disbursement1.setPaymentMethod(
                DisbursePaymentMethod.CASH
        );
        disbursement1.setLoanApproval(loanApproval1);

        disbursement2 = new Disbursement();
        disbursement2.setId(2L);
        disbursement2.setAmount(75000.0);
        disbursement2.setPaymentMethod(
                DisbursePaymentMethod.CHEQUE
        );
        disbursement2.setLoanApproval(loanApproval1);

        disbursement3 = new Disbursement();
        disbursement3.setId(3L);
        disbursement3.setAmount(100000.0);
        disbursement3.setPaymentMethod(
                DisbursePaymentMethod.ELECTRONIC_TRANSFER
        );
        disbursement3.setLoanApproval(loanApproval2);
    }

    @Test
    public void registerTest() {

        DisbursementRegisterDto disbursementRegisterDto =
                new DisbursementRegisterDto(
                        50000.0,
                        DisbursePaymentMethod.CASH,
                        1L
                );

        when(loanApprovalRepository.findById(1L))
                .thenReturn(Optional.of(loanApproval1));

        disbursementService.register(disbursementRegisterDto);

        verify(
                loanApprovalRepository,
                times(1)
        ).findById(1L);

        verify(
                disbursementRepository,
                times(1)
        ).save(any(Disbursement.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        Page<Disbursement> pageDisbursement =
                new PageImpl<>(
                        List.of(disbursement1, disbursement2)
                );

        when(disbursementRepository.findAll(pageable1))
                .thenReturn(pageDisbursement);

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        pageDisbursement =
                new PageImpl<>(
                        List.of(
                                disbursement1,
                                disbursement2,
                                disbursement3
                        )
                );

        when(disbursementRepository.findAll(pageable2))
                .thenReturn(pageDisbursement);

        Assertions.assertEquals(
                2,
                disbursementService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                disbursementService.getAll(0, 3).size()
        );

        verify(
                disbursementRepository,
                times(1)
        ).findAll(pageable1);

        verify(
                disbursementRepository,
                times(1)
        ).findAll(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(disbursementRepository.findById(1L))
                .thenReturn(Optional.of(disbursement1));

        DisbursementResponseDto disbursementResponseDto =
                DisbursementResponseMapper.mapEntityToDto(
                        disbursement1
                );

        Assertions.assertEquals(
                disbursementResponseDto,
                disbursementService.getById(1L)
        );

        verify(
                disbursementRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(disbursementRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Disbursement id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> disbursementService.getById(10L)
                ).getMessage()
        );

        verify(
                disbursementRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(disbursementRepository.findById(1L))
                .thenReturn(Optional.of(disbursement1));

        disbursementService.delete(1L);

        verify(
                disbursementRepository,
                times(1)
        ).findById(1L);

        verify(
                disbursementRepository,
                times(1)
        ).delete(disbursement1);
    }

    @Test
    public void deleteTestNotFound() {

        when(disbursementRepository.findById(10L))
                .thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Disbursement id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> disbursementService.delete(10L)
                ).getMessage()
        );

        verify(
                disbursementRepository,
                times(1)
        ).findById(10L);

        verify(
                disbursementRepository,
                never()
        ).delete(any(Disbursement.class));
    }
}