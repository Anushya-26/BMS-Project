package com.springboot.bank.repository;

import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import com.springboot.bank.model.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findByCustomerId(Long customerId);

    List<Account> findByStatus(Status status);

    List<Account> findByType(AccountType type);

    Page<Account> findByIsActiveTrue(Pageable pageable);

    Optional<Account> findByIdAndIsActiveTrue(long id);

    long countByIsActiveTrue();
}