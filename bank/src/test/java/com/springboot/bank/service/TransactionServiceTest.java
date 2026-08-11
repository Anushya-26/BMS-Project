package com.springboot.bank.service;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.dto.response.TransactionResponseDto;
import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.TransactionResponseMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Transaction;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.TransactionRepository;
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

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @InjectMocks
    private TransactionService transactionService;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AccountRepository accountRepository;

    private Account account1;
    private Account account2;

    private Transaction transaction1;
    private Transaction transaction2;
    private Transaction transaction3;

    @BeforeEach
    public void init() {

        account1 = new Account();
        account1.setId(1L);
        account1.setBalance(10000.0);
        account1.setActive(true);

        account2 = new Account();
        account2.setId(2L);
        account2.setBalance(5000.0);
        account2.setActive(true);


        transaction1 = new Transaction();
        transaction1.setId(1L);
        transaction1.setAmount(1000.0);
        transaction1.setTransactionType(TransactionType.DEPOSIT);
        transaction1.setTransactionMode(TransactionMode.UPI);
        transaction1.setDescription("Cash deposit");
        transaction1.setTransactionDate(Instant.now());
        transaction1.setAccount(account1);


        transaction2 = new Transaction();
        transaction2.setId(2L);
        transaction2.setAmount(2000.0);
        transaction2.setTransactionType(TransactionType.WITHDRAW);
        transaction2.setTransactionMode(TransactionMode.NEFT);
        transaction2.setDescription("Cash withdrawal");
        transaction2.setTransactionDate(Instant.now());
        transaction2.setAccount(account1);


        transaction3 = new Transaction();
        transaction3.setId(3L);
        transaction3.setAmount(3000.0);
        transaction3.setTransactionType(TransactionType.TRANSFER);
        transaction3.setTransactionMode(TransactionMode.IMPS);
        transaction3.setDescription("Money transfer");
        transaction3.setTransactionDate(Instant.now());
        transaction3.setAccount(account2);
    }

    @Test
    public void registerDepositTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        1000.0,
                        TransactionType.DEPOSIT,
                        TransactionMode.UPI,
                        "Cash deposit",
                        1L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(1L)
        ).thenReturn(Optional.of(account1));

        transactionService.register(transactionRegisterDto);

        Assertions.assertEquals(
                11000.0,
                account1.getBalance()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                accountRepository,
                times(1)
        ).save(account1);

        verify(
                transactionRepository,
                times(1)
        ).save(any(Transaction.class));
    }

    @Test
    public void registerWithdrawTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        2000.0,
                        TransactionType.WITHDRAW,
                        TransactionMode.UPI,
                        "Cash withdrawal",
                        1L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(1L)
        ).thenReturn(Optional.of(account1));

        transactionService.register(transactionRegisterDto);

        Assertions.assertEquals(
                8000.0,
                account1.getBalance()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                accountRepository,
                times(1)
        ).save(account1);

        verify(
                transactionRepository,
                times(1)
        ).save(any(Transaction.class));
    }

    @Test
    public void registerTransferTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        3000.0,
                        TransactionType.TRANSFER,
                        TransactionMode.IMPS,
                        "Money transfer",
                        1L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(1L)
        ).thenReturn(Optional.of(account1));

        transactionService.register(transactionRegisterDto);

        Assertions.assertEquals(
                7000.0,
                account1.getBalance()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                accountRepository,
                times(1)
        ).save(account1);

        verify(
                transactionRepository,
                times(1)
        ).save(any(Transaction.class));
    }

    @Test
    public void registerInsufficientBalanceTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        15000.0,
                        TransactionType.WITHDRAW,
                        TransactionMode.UPI,
                        "Large withdrawal",
                        1L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(1L)
        ).thenReturn(Optional.of(account1));

        Assertions.assertEquals(
                "Insufficient balance. Available balance: 10000.0",
                Assertions.assertThrows(
                        IllegalArgumentException.class,
                        () -> transactionService.register(transactionRegisterDto)
                ).getMessage()
        );

        Assertions.assertEquals(
                10000.0,
                account1.getBalance()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                accountRepository,
                never()
        ).save(any(Account.class));

        verify(
                transactionRepository,
                never()
        ).save(any(Transaction.class));
    }

    @Test
    public void registerAccountNotFoundTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        1000.0,
                        TransactionType.DEPOSIT,
                        TransactionMode.UPI,
                        "Cash deposit",
                        10L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Account not found or inactive",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> transactionService.register(transactionRegisterDto)
                ).getMessage()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(10L);

        verify(
                accountRepository,
                never()
        ).save(any(Account.class));

        verify(
                transactionRepository,
                never()
        ).save(any(Transaction.class));
    }

    @Test
    public void registerInvalidAmountTest() {

        TransactionRegisterDto transactionRegisterDto =
                new TransactionRegisterDto(
                        -100.0,
                        TransactionType.DEPOSIT,
                        TransactionMode.UPI,
                        "Invalid amount",
                        1L
                );

        when(
                accountRepository.findByIdAndIsActiveTrue(1L)
        ).thenReturn(Optional.of(account1));

        Assertions.assertEquals(
                "Amount must be greater than zero",
                Assertions.assertThrows(
                        IllegalArgumentException.class,
                        () -> transactionService.register(transactionRegisterDto)
                ).getMessage()
        );

        Assertions.assertEquals(
                10000.0,
                account1.getBalance()
        );

        verify(
                accountRepository,
                times(1)
        ).findByIdAndIsActiveTrue(1L);

        verify(
                accountRepository,
                never()
        ).save(any(Account.class));

        verify(
                transactionRepository,
                never()
        ).save(any(Transaction.class));
    }

    @Test
    public void getAllTest() {

        int page = 0;
        int size = 2;

        Pageable pageable1 =
                PageRequest.of(page, size);

        Page<Transaction> pageTransaction =
                new PageImpl<>(
                        List.of(
                                transaction1,
                                transaction2
                        )
                );

        when(
                transactionRepository.findAll(pageable1)
        ).thenReturn(pageTransaction);


        size = 3;

        Pageable pageable2 =
                PageRequest.of(page, size);

        pageTransaction =
                new PageImpl<>(
                        List.of(
                                transaction1,
                                transaction2,
                                transaction3
                        )
                );

        when(
                transactionRepository.findAll(pageable2)
        ).thenReturn(pageTransaction);


        Assertions.assertEquals(
                2,
                transactionService.getAll(0, 2).size()
        );

        Assertions.assertEquals(
                3,
                transactionService.getAll(0, 3).size()
        );


        verify(
                transactionRepository,
                times(1)
        ).findAll(pageable1);

        verify(
                transactionRepository,
                times(1)
        ).findAll(pageable2);
    }

    @Test
    public void getByIdTestPresent() {

        when(
                transactionRepository.findById(1L)
        ).thenReturn(
                Optional.of(transaction1)
        );

        TransactionResponseDto transactionResponseDto =
                TransactionResponseMapper.mapEntityToDto(transaction1);

        Assertions.assertEquals(
                transactionResponseDto,
                transactionService.getById(1L)
        );

        verify(
                transactionRepository,
                times(1)
        ).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {

        when(
                transactionRepository.findById(10L)
        ).thenReturn(Optional.empty());

        Assertions.assertEquals(
                "Transaction id is invalid",
                Assertions.assertThrows(
                        ResourceNotFoundException.class,
                        () -> transactionService.getById(10L)
                ).getMessage()
        );

        verify(
                transactionRepository,
                times(1)
        ).findById(10L);
    }
}