package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanApprovalRegisterDto;
import com.springboot.bank.dto.response.LoanApprovalResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanApprovalResponseMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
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
public class LoanApprovalServiceTest {

    @InjectMocks
    private LoanApprovalService loanApprovalService;

    @Mock
    private LoanApprovalRepository loanApprovalRepository;

    @Mock
    private LoanApplicationRepository loanApplicationRepository;

    @Mock
    private AdminRepository adminRepository;

    private LoanApproval loanApproval1;
    private LoanApproval loanApproval2;
    private LoanApproval loanApproval3;

    private LoanApplication loanApplication1;
    private LoanApplication loanApplication2;

    private Admin admin1;
    private Admin admin2;

    private User user1;
    private User user2;

    @BeforeEach
    public void init() {

        user1 = new User();
        user1.setId(1L);
        user1.setName("John");
        user1.setUsername("john123");
        user1.setEmail("john@gmail.com");
        user1.setPhoneNumber("9876543210");
        user1.setAddress("Trivandrum");

        user2 = new User();
        user2.setId(2L);
        user2.setName("Bob");
        user2.setUsername("bob123");
        user2.setEmail("bob@gmail.com");
        user2.setPhoneNumber("9876543211");
        user2.setAddress("Kochi");

        admin1 = new Admin();
        admin1.setId(1L);
        admin1.setUser(user1);

        admin2 = new Admin();
        admin2.setId(2L);
        admin2.setUser(user2);

        loanApplication1 = new LoanApplication();
        loanApplication1.setId(1L);
        loanApplication1.setLoanAmount(100000.0);
        loanApplication1.setPurpose("Home Loan");

        loanApplication2 = new LoanApplication();
        loanApplication2.setId(2L);
        loanApplication2.setLoanAmount(200000.0);
        loanApplication2.setPurpose("Education Loan");

        loanApproval1 = new LoanApproval();
        loanApproval1.setId(1L);
        loanApproval1.setSanctionAmount(100000.0);
        loanApproval1.setInterest(7.5);
        loanApproval1.setStatus(Status.PROCESSING);
        loanApproval1.setRemarks("Under verification");
        loanApproval1.setLoanApplication(loanApplication1);
        loanApproval1.setAdmin(admin1);

        loanApproval2 = new LoanApproval();
        loanApproval2.setId(2L);
        loanApproval2.setSanctionAmount(200000.0);
        loanApproval2.setInterest(8.0);
        loanApproval2.setStatus(Status.SUCCESS);
        loanApproval2.setRemarks("Loan approved");
        loanApproval2.setLoanApplication(loanApplication2);
        loanApproval2.setAdmin(admin1);

        loanApproval3 = new LoanApproval();
        loanApproval3.setId(3L);
        loanApproval3.setSanctionAmount(300000.0);
        loanApproval3.setInterest(8.5);
        loanApproval3.setStatus(Status.FAILURE);
        loanApproval3.setRemarks("Loan rejected");
        loanApproval3.setLoanApplication(loanApplication2);
        loanApproval3.setAdmin(admin2);
    }

    @Test
    public void registerTest() {

        LoanApprovalRegisterDto loanApprovalRegisterDto =
                new LoanApprovalRegisterDto(
                        100000.0,
                        7.5,
                        Status.PROCESSING,
                        "Under verification",
                        1L,
                        1L
                );

        when(loanApplicationRepository.findById(1L))
                .thenReturn(Optional.of(loanApplication1));

        when(adminRepository.findById(1L))
                .thenReturn(Optional.of(admin1));

        loanApprovalService.register(loanApprovalRegisterDto);

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(1L);

        verify(
                adminRepository,
                times(1)
        ).findById(1L);

        verify(
                loanApprovalRepository,
                times(1)
        ).save(any(LoanApproval.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        Page<LoanApproval> pageLoanApproval =
                new PageImpl<>(
                        List.of(
                                loanApproval1,
                                loanApproval2
                        )
                );

        when(
                loanApprovalRepository.findAll(pageable1)
        ).thenReturn(pageLoanApproval);

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        pageLoanApproval =
                new PageImpl<>(
                        List.of(
                                loanApproval1,
                                loanApproval2,
                                loanApproval3
                        )
                );

        when(
                loanApprovalRepository.findAll(pageable2)
        ).thenReturn(pageLoanApproval);

        Assertions.assertEquals(
                2,
                loanApprovalService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                loanApprovalService.getAll(0, 3).size()
        );

        verify(
                loanApprovalRepository,
                times(1)
        ).findAll(pageable1);

        verify(
                loanApprovalRepository,
                times(1)
        ).findAll(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(
                loanApprovalRepository.findById(1L)
        ).thenReturn(
                Optional.of(loanApproval1)
        );

        LoanApprovalResponseDto loanApprovalResponseDto =
                LoanApprovalResponseMapper.mapEntityToDto(
                        loanApproval1
                );

        Assertions.assertEquals(
                loanApprovalResponseDto,
                loanApprovalService.getById(1L)
        );

        verify(
                loanApprovalRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(
                loanApprovalRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Loan Approval id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> loanApprovalService.getById(10L)
                ).getMessage()
        );

        verify(
                loanApprovalRepository,
                times(1)
        ).findById(10L);
    }
}