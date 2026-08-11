package com.springboot.bank.service;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.dto.response.BranchResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.BranchResponseMapper;
import com.springboot.bank.model.Branch;
import com.springboot.bank.repository.BranchRepository;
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

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BranchServiceTest {

    @InjectMocks
    private BranchService branchService;

    @Mock
    private BranchRepository branchRepository;

    private Branch branch1;
    private Branch branch2;
    private Branch branch3;

    @BeforeEach
    public void init() {

        branch1 = new Branch();
        branch1.setId(1L);
        branch1.setName("Main Branch");
        branch1.setLocation("Trivandrum");
        branch1.setIfsc("SBIN0001234");
        branch1.setContact("9876543210");
        branch1.setActive(true);

        branch2 = new Branch();
        branch2.setId(2L);
        branch2.setName("Kochi Branch");
        branch2.setLocation("Kochi");
        branch2.setIfsc("SBIN0005678");
        branch2.setContact("9876543211");
        branch2.setActive(true);

        branch3 = new Branch();
        branch3.setId(3L);
        branch3.setName("Kollam Branch");
        branch3.setLocation("Kollam");
        branch3.setIfsc("SBIN0009012");
        branch3.setContact("9876543212");
        branch3.setActive(true);
    }

    @Test
    public void registerTest() {

        BranchRegisterDto branchRegisterDto =
                new BranchRegisterDto(
                        "Main Branch",
                        "Trivandrum",
                        "SBIN0001234",
                        "9876543210"
                );

        branchService.register(branchRegisterDto);

        verify(branchRepository, times(1))
                .save(any(Branch.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        when(branchRepository.findAllByIsActiveTrue(pageable1))
                .thenReturn(List.of(branch1, branch2));

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        when(branchRepository.findAllByIsActiveTrue(pageable2))
                .thenReturn(List.of(branch1, branch2, branch3));

        Assertions.assertEquals(
                2,
                branchService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                branchService.getAll(0, 3).size()
        );

        verify(
                branchRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable1);

        verify(
                branchRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(branchRepository.findById(1L))
                .thenReturn(java.util.Optional.of(branch1));

        BranchResponseDto branchResponseDto =
                BranchResponseMapper.mapEntityToDto(branch1);

        Assertions.assertEquals(
                branchResponseDto,
                branchService.getById(1L)
        );

        verify(
                branchRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(branchRepository.findById(10L))
                .thenReturn(java.util.Optional.empty());

        Assertions.assertEquals(
                "Branch id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> branchService.getById(10L)
                ).getMessage()
        );

        verify(
                branchRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(branchRepository.findByIdAndIsActiveTrue(1L))
                .thenReturn(java.util.Optional.of(branch1));

        branchService.delete(1L);

        Assertions.assertFalse(
                branch1.isActive()
        );

        verify(
                branchRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                branchRepository,
                times(1)
        ).save(branch1);
    }

    @Test
    public void deleteTestNotFound() {

        when(branchRepository.findByIdAndIsActiveTrue(10L))
                .thenReturn(java.util.Optional.empty());

        Assertions.assertEquals(
                "Branch id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> branchService.delete(10L)
                ).getMessage()
        );

        verify(
                branchRepository,
                times(1)
        ).findByIdAndIsActiveTrue(10L);

        verify(
                branchRepository,
                never()
        ).save(any(Branch.class));
    }
}