package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.dto.response.LoanApplicationResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanApplicationResponseMapper;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.CustomerRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.LoanApprovalRepository;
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
public class LoanApplicationServiceTest {

    @InjectMocks
    private LoanApplicationService loanApplicationService;

    @Mock
    private LoanApplicationRepository loanApplicationRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private LoanTypeRepository loanTypeRepository;

    @Mock
    private LoanApprovalRepository loanApprovalRepository;

    private LoanApplication loanApplication1;
    private LoanApplication loanApplication2;
    private LoanApplication loanApplication3;

    private Customer customer1;
    private Customer customer2;

    private LoanType loanType1;
    private LoanType loanType2;

    private User user1;
    private User user2;

    private LoanApproval loanApproval1;
    private LoanApproval loanApproval2;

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

        customer1 = new Customer();
        customer1.setId(1L);
        customer1.setUser(user1);

        customer2 = new Customer();
        customer2.setId(2L);
        customer2.setUser(user2);

        loanType1 = new LoanType();
        loanType1.setId(1L);
        loanType1.setName("Home Loan");

        loanType2 = new LoanType();
        loanType2.setId(2L);
        loanType2.setName("Education Loan");

        loanApplication1 = new LoanApplication();
        loanApplication1.setId(1L);
        loanApplication1.setLoanAmount(100000.0);
        loanApplication1.setPurpose("Home construction");
        loanApplication1.setCustomer(customer1);
        loanApplication1.setLoanType(loanType1);
        loanApplication1.setActive(true);

        loanApplication2 = new LoanApplication();
        loanApplication2.setId(2L);
        loanApplication2.setLoanAmount(200000.0);
        loanApplication2.setPurpose("Education");
        loanApplication2.setCustomer(customer1);
        loanApplication2.setLoanType(loanType1);
        loanApplication2.setActive(true);

        loanApplication3 = new LoanApplication();
        loanApplication3.setId(3L);
        loanApplication3.setLoanAmount(300000.0);
        loanApplication3.setPurpose("Business");
        loanApplication3.setCustomer(customer2);
        loanApplication3.setLoanType(loanType2);
        loanApplication3.setActive(true);

        loanApproval1 = new LoanApproval();
        loanApproval1.setId(1L);
        loanApproval1.setLoanApplication(loanApplication1);
        loanApproval1.setStatus(Status.PROCESSING);

        loanApproval2 = new LoanApproval();
        loanApproval2.setId(2L);
        loanApproval2.setLoanApplication(loanApplication2);
        loanApproval2.setStatus(Status.PROCESSING);
    }

    @Test
    public void registerTest() {

        LoanApplicationRegisterDto loanApplicationRegisterDto =
                new LoanApplicationRegisterDto(
                        100000.0,
                        "Home construction",
                        1L,
                        1L
                );

        when(customerRepository.findById(1L))
                .thenReturn(Optional.of(customer1));

        when(loanTypeRepository.findById(1L))
                .thenReturn(Optional.of(loanType1));

        loanApplicationService.register(loanApplicationRegisterDto);

        verify(
                customerRepository,
                times(1)
        ).findById(1L);

        verify(
                loanTypeRepository,
                times(1)
        ).findById(1L);

        verify(
                loanApplicationRepository,
                times(1)
        ).save(any(LoanApplication.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        when(
                loanApplicationRepository
                        .findAllByIsActiveTrue(pageable1)
        ).thenReturn(
                List.of(
                        loanApplication1,
                        loanApplication2
                )
        );

        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        when(
                loanApplicationRepository
                        .findAllByIsActiveTrue(pageable2)
        ).thenReturn(
                List.of(
                        loanApplication1,
                        loanApplication2,
                        loanApplication3
                )
        );

        Assertions.assertEquals(
                2,
                loanApplicationService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                loanApplicationService.getAll(0, 3).size()
        );

        verify(
                loanApplicationRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable1);

        verify(
                loanApplicationRepository,
                times(1)
        ).findAllByIsActiveTrue(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(
                loanApplicationRepository.findById(1L)
        ).thenReturn(
                Optional.of(loanApplication1)
        );

        LoanApplicationResponseDto loanApplicationResponseDto =
                LoanApplicationResponseMapper
                        .mapEntityToDto(loanApplication1);

        Assertions.assertEquals(
                loanApplicationResponseDto,
                loanApplicationService.getById(1L)
        );

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(
                loanApplicationRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Loan Application id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> loanApplicationService.getById(10L)
                ).getMessage()
        );

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(10L);
    }

    @Test
    public void deleteTest() {

        when(
                loanApplicationRepository.findById(1L)
        ).thenReturn(
                Optional.of(loanApplication1)
        );

        when(
                loanApprovalRepository.findByLoanApplicationId(1L)
        ).thenReturn(
                Optional.of(loanApproval1)
        );

        loanApplicationService.delete(1L);

        Assertions.assertFalse(
                loanApplication1.isActive()
        );

        Assertions.assertEquals(
                Status.FAILURE,
                loanApproval1.getStatus()
        );

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(1L);

        verify(
                loanApprovalRepository,
                times(1)
        ).findByLoanApplicationId(1L);

        verify(
                loanApprovalRepository,
                times(1)
        ).save(loanApproval1);

        verify(
                loanApplicationRepository,
                times(1)
        ).save(loanApplication1);
    }

    @Test
    public void deleteTestNotFound() {

        when(
                loanApplicationRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Loan Application id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> loanApplicationService.delete(10L)
                ).getMessage()
        );

        verify(
                loanApplicationRepository,
                times(1)
        ).findById(10L);

        verify(
                loanApprovalRepository,
                never()
        ).findByLoanApplicationId(10L);

        verify(
                loanApprovalRepository,
                never()
        ).save(any(LoanApproval.class));

        verify(
                loanApplicationRepository,
                never()
        ).save(any(LoanApplication.class));
    }
}