package com.springboot.bank.service;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.mapper.TransactionRegisterMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Transaction;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.TransactionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public void register(@Valid TransactionRegisterDto transactionRegisterDto) {

        Account account = accountRepository.findById(transactionRegisterDto.accountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        Transaction transaction = TransactionRegisterMapper.mapDtoToEntity(transactionRegisterDto);

        transaction.setAccount(account);

        transactionRepository.save(transaction);
    }

}