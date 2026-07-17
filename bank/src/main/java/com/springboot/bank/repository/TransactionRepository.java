package com.springboot.bank.repository;

import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import com.springboot.bank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByTransactionType(TransactionType transactionType);

    List<Transaction> findByTransactionMode(TransactionMode transactionMode);

}