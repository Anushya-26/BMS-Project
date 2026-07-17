package com.springboot.bank.repository;

import com.springboot.bank.model.Disbursement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DisbursementRepository extends JpaRepository<Disbursement, Long> {

    Optional<Disbursement> findByLoanApprovalId(Long loanApprovalId);

}