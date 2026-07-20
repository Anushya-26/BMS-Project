package com.springboot.bank.repository;

import com.springboot.bank.model.LoanApplication;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    List<LoanApplication> findByCustomerId(Long customerId);

    List<LoanApplication> findByLoanTypeId(Long loanTypeId);

    @Query("""
            select l
            from LoanApplication l
            where l.employee is null
            """)
    List<LoanApplication> getUnassignedLoanApplication(Pageable pageable);
}