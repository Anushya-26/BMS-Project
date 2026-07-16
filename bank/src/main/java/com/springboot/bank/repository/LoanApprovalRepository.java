package com.springboot.bank.repository;

import com.springboot.bank.model.LoanApproval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanApprovalRepository extends JpaRepository<LoanApproval, Long> {
}