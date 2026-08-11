package com.springboot.bank.service;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.dto.response.TransactionResponseDto;
import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.TransactionRegisterMapper;
import com.springboot.bank.mapper.TransactionResponseMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Transaction;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.TransactionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    @Transactional
    public void register(@Valid TransactionRegisterDto transactionRegisterDto) {

        Account account = accountRepository
                .findByIdAndIsActiveTrue(transactionRegisterDto.accountId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Account not found or inactive"));

        double amount = transactionRegisterDto.amount();

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        TransactionType type = transactionRegisterDto.transactionType();

        // DEPOSIT
        if (type == TransactionType.DEPOSIT) {

            account.setBalance(account.getBalance() + amount);

        }

        // WITHDRAW
        else if (type == TransactionType.WITHDRAW) {

            if (account.getBalance() < amount) {
                throw new IllegalArgumentException(
                        "Insufficient balance. Available balance: "
                                + account.getBalance()
                );
            }

            account.setBalance(account.getBalance() - amount);
        }

        // TRANSFER
        else if (type == TransactionType.TRANSFER) {

            if (account.getBalance() < amount) {
                throw new IllegalArgumentException(
                        "Insufficient balance. Available balance: "
                                + account.getBalance()
                );
            }

            account.setBalance(account.getBalance() - amount);
        }

        // Save updated balance
        accountRepository.save(account);

        // Create transaction
        Transaction transaction =
                TransactionRegisterMapper.mapDtoToEntity(transactionRegisterDto);

        transaction.setAccount(account);

        transactionRepository.save(transaction);
    }
    public List<TransactionResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Transaction> list = transactionRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(TransactionResponseMapper::mapEntityToDto)
                .toList();
    }
    public TransactionResponseDto getById(long id) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction id is invalid"));

        return TransactionResponseMapper.mapEntityToDto(transaction);

    }
    public List<TransactionResponseDto> getByAccount(Long accountId) {

        return transactionRepository.findByAccountId(accountId)
                .stream()
                .map(TransactionResponseMapper::mapEntityToDto)
                .toList();

    }
    public List<TransactionResponseDto> getByType(TransactionType transactionType) {

        return transactionRepository.findByTransactionType(transactionType)
                .stream()
                .map(TransactionResponseMapper::mapEntityToDto)
                .toList();

    }
    public List<TransactionResponseDto> getByMode(TransactionMode transactionMode) {

        return transactionRepository.findByTransactionMode(transactionMode)
                .stream()
                .map(TransactionResponseMapper::mapEntityToDto)
                .toList();

    }

    public List<TransactionResponseDto> getTransactionByUsername(String username) {
        List<Transaction> list = transactionRepository.getTransactionByUsername(username);
        return list.stream()
                .map(TransactionResponseMapper :: mapEntityToDto)
                .toList();
    }

    public List<TransactionResponseDto> getRecentTransaction(String username) {
        List<Transaction> list = transactionRepository.findTop5ByAccountCustomerUserUsernameOrderByTransactionDateDesc(username);
        return list.stream()
                .map(TransactionResponseMapper :: mapEntityToDto)
                .toList();
        }

    public List<TransactionResponseDto> getTransactionsByMonthAndYear(int month, int year) {

            ZoneId zone = ZoneId.systemDefault();

            LocalDate startDate = LocalDate.of(year, month, 1);
            LocalDate endDate = startDate.plusMonths(1);

            Instant start = startDate
                    .atStartOfDay(zone)
                    .toInstant();

            Instant end = endDate
                    .atStartOfDay(zone)
                    .toInstant();

            return transactionRepository.findByTransactionDateBetween(start, end);
        }
}