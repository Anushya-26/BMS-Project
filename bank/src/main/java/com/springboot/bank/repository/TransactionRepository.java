package com.springboot.bank.repository;

import com.springboot.bank.dto.response.TransactionResponseDto;
import com.springboot.bank.enums.TransactionMode;
import com.springboot.bank.enums.TransactionType;
import com.springboot.bank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccountId(Long accountId);

    List<Transaction> findByTransactionType(TransactionType transactionType);

    List<Transaction> findByTransactionMode(TransactionMode transactionMode);
    @Query("""
    SELECT COALESCE(SUM(t.amount), 0)
    FROM Transaction t
    WHERE FUNCTION('MONTH', t.transactionDate) = FUNCTION('MONTH', CURRENT_DATE)
      AND FUNCTION('YEAR', t.transactionDate) = FUNCTION('YEAR', CURRENT_DATE)
    """)
    Long findCurrentMonthTransactionSum();

    @Query("""
            SELECT t
            FROM Transaction t
            JOIN t.account a
            JOIN a.customer c
            JOIN c.user u
            WHERE u.username = ?1
            """)
    List<Transaction> getTransactionByUsername(String username);

    List<Transaction> findTop5ByAccountCustomerUserUsernameOrderByTransactionDateDesc(String username);

    List<TransactionResponseDto> findByTransactionDateBetween(Instant start, Instant end);
}