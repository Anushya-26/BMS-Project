package com.springboot.bank.service;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.dto.request.AccountUpdateDto;
import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.AccountResponseMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.CustomerRepository;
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
public class AccountServiceTest {

    @InjectMocks
    private AccountService accountService;

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private BranchRepository branchRepository;

    private Account account1;
    private Account account2;
    private Account account3;

    private Customer customer1;
    private Customer customer2;

    private Branch branch1;
    private Branch branch2;

    private User user1;
    private User user2;

    @BeforeEach
    public void init() {
        user1 = new User();
        user1.setUsername("john123");
        user2 = new User();
        user2.setUsername("bob123");


        customer1 = new Customer();
        customer1.setId(1L);
        customer1.setUser(user1);

        customer2 = new Customer();
        customer2.setId(2L);
        customer2.setUser(user2);


        branch1 = new Branch();
        branch1.setId(1L);

        branch2 = new Branch();
        branch2.setId(2L);

        account1 = new Account();
        account1.setId(1L);
        account1.setCustomer(customer1);
        account1.setBranch(branch1);
        account1.setType(AccountType.SAVINGS);
        account1.setStatus(Status.SUCCESS);
        account1.setActive(true);

        account2 = new Account();
        account2.setId(2L);
        account2.setCustomer(customer1);
        account2.setBranch(branch1);
        account2.setType(AccountType.CURRENT);
        account2.setStatus(Status.FAILURE);
        account2.setActive(true);

        account3 = new Account();
        account3.setId(3L);
        account3.setCustomer(customer2);
        account3.setBranch(branch2);
        account3.setType(AccountType.BUSINESS);
        account3.setStatus(Status.PROCESSING);
        account3.setActive(true);
    }

    @Test
    public void registerTest() {
        AccountRegisterDto accountRegisterDto = new AccountRegisterDto(
                        AccountType.SAVINGS,
                        1000.0,
                        Status.PROCESSING,
                        1L,
                        1L
        );
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer1));
        when(branchRepository.findById(1L)).thenReturn(Optional.of(branch1));
        accountService.register(accountRegisterDto);
        verify(customerRepository,times(1)).findById(1L);
        verify(branchRepository,times(1)).findById(1L);
        verify(accountRepository,times(1)).save(any(Account.class));
    }

    @Test
    public void getByIdTestPresent(){
        when(accountRepository.findByIdAndIsActiveTrue(1L)).thenReturn(Optional.of(account1));
        AccountResponseDto accountRespDto = AccountResponseMapper.mapEntityToDto(account1);
        Assertions.assertEquals(accountRespDto , accountService.getById(1));
        verify(accountRepository, times(1)).findByIdAndIsActiveTrue(1L);
    }
    @Test
    public void getByIdTestNotPresent(){
        when(accountRepository.findByIdAndIsActiveTrue(10L)).thenReturn(Optional.empty());
        Assertions.assertEquals("Account id is invalid" ,
                Assertions.assertThrows(ResourceNotFoundException.class, ()-> {
                    accountService.getById(10);
                }).getMessage() );
    }

    @Test
    public void getAllTest() {
        int page = 0;
        int size = 2;
        Pageable pageable1 = PageRequest.of(page,size);
        Page<Account> pageAccount = new PageImpl<>(List.of(account1,account2));
        when(accountRepository.findByIsActiveTrue(pageable1)).thenReturn(pageAccount);

        size = 3;
        Pageable pageable2 = PageRequest.of(page,size);
        pageAccount = new PageImpl<>(List.of(account1,account2,account3));
        when(accountRepository.findByIsActiveTrue(pageable2)).thenReturn(pageAccount);

        Assertions.assertEquals(2, accountService.getAll(0,2).size());
        Assertions.assertEquals(3, accountService.getAll(0,3).size());

        Assertions.assertThrows(RuntimeException.class, ()-> accountService.getAll(0,0));

        verify(accountRepository , times(1)).findByIsActiveTrue(pageable1);
        verify(accountRepository , times(1)).findByIsActiveTrue(pageable2);
    }

    @Test
    public void updateTest() {
        when(accountRepository.findByIdAndIsActiveTrue(1L)).thenReturn(Optional.of(account1));
        AccountUpdateDto accountUpdateDto =
                new AccountUpdateDto(
                        AccountType.SALARY,
                        Status.SUCCESS
                );
        accountService.update(1L,accountUpdateDto);
        verify(accountRepository, times(1)).findByIdAndIsActiveTrue(1L);
        verify( accountRepository,times(1)).save(account1);
    }

    @Test
    public void deleteTest() {
        when(accountRepository.findByIdAndIsActiveTrue(10L)).thenReturn(Optional.of(account1));
        accountService.delete(10L);
        Assertions.assertFalse(account1.isActive());
        verify(accountRepository, times(1)).findByIdAndIsActiveTrue(10L);
        verify(accountRepository, times(1)).save(account1);
    }

    @Test
    public void deleteTestNotFound() {
        when(accountRepository.findByIdAndIsActiveTrue(10L)).thenReturn(Optional.empty());
        Assertions.assertEquals("Account id is invalid",
                Assertions.assertThrows(ResourceNotFoundException.class,
                        () -> accountService.delete(10L)).getMessage());
        verify(accountRepository,times(1)).findByIdAndIsActiveTrue(10L);
        verify(accountRepository,never()).save(any(Account.class));
    }

}