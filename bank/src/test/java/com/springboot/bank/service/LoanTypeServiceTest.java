package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.dto.response.LoanTypeResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanTypeResponseMapper;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.repository.LoanTypeRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoanTypeServiceTest {

    @InjectMocks
    private LoanTypeService loanTypeService;

    @Mock
    private LoanTypeRepository loanTypeRepository;

    private LoanType loanType1;
    private LoanType loanType2;
    private LoanType loanType3;

    @BeforeEach
    public void init() {

        loanType1 = new LoanType();
        loanType1.setId(1L);
        loanType1.setName("Home Loan");
        loanType1.setInterest(7.5);
        loanType1.setMax_amount(1000000.0);
        loanType1.setMin_amount(100000.0);
        loanType1.setTensure(120);
        loanType1.setActive(true);

        loanType2 = new LoanType();
        loanType2.setId(2L);
        loanType2.setName("Education Loan");
        loanType2.setInterest(8.0);
        loanType2.setMax_amount(500000.0);
        loanType2.setMin_amount(50000.0);
        loanType2.setTensure(60);
        loanType2.setActive(true);

        loanType3 = new LoanType();
        loanType3.setId(3L);
        loanType3.setName("Business Loan");
        loanType3.setInterest(9.0);
        loanType3.setMax_amount(2000000.0);
        loanType3.setMin_amount(200000.0);
        loanType3.setTensure(180);
        loanType3.setActive(true);
    }

    @Test
    public void registerTest() {

        LoanTypeRegisterDto loanTypeRegisterDto =
                new LoanTypeRegisterDto(
                        "Home Loan",
                        7.5,
                        1000000.0,
                        100000.0,
                        120
                );

        loanTypeService.register(loanTypeRegisterDto);

        verify(
                loanTypeRepository,
                times(1)
        ).save(any(LoanType.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        when(
                loanTypeRepository.findAllByIsActiveTrue(pageable1)
        ).thenReturn(
                List.of(
                        loanType1,
                        loanType2
                )
        );

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        when(
                loanTypeRepository.findAllByIsActiveTrue(pageable2)
        ).thenReturn(
                List.of(
                        loanType1,
                        loanType2,
                        loanType3
                )
        );

        Assertions.assertEquals(
                2,
                loanTypeService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                loanTypeService.getAll(0, 3).size()
        );

        verify(
                loanTypeRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable1);

        verify(
                loanTypeRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(
                loanTypeRepository.findById(1L)
        ).thenReturn(
                Optional.of(loanType1)
        );

        LoanTypeResponseDto loanTypeResponseDto =
                LoanTypeResponseMapper.mapEntityToDto(loanType1);

        Assertions.assertEquals(
                loanTypeResponseDto,
                loanTypeService.getById(1L)
        );

        verify(
                loanTypeRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(
                loanTypeRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Loan Type id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> loanTypeService.getById(10L)
                ).getMessage()
        );

        verify(
                loanTypeRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(
                loanTypeRepository.findById(1L)
        ).thenReturn(
                Optional.of(loanType1)
        );

        loanTypeService.delete(1L);

        Assertions.assertFalse(
                loanType1.isActive()
        );

        verify(
                loanTypeRepository,
                times(1)
        ).findById(1L);

        verify(
                loanTypeRepository,
                times(1)
        ).save(loanType1);
    }

    @Test
    public void deleteTestNotFound() {

        when(
                loanTypeRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Loan Type id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> loanTypeService.delete(10L)
                ).getMessage()
        );

        verify(
                loanTypeRepository,
                times(1)
        ).findById(10L);

        verify(
                loanTypeRepository,
                never()
        ).save(any(LoanType.class));
    }
}