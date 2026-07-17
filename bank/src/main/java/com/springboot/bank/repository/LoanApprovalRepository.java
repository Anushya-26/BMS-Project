package com.springboot.bank.repository;

import com.springboot.bank.enums.Status;
import com.springboot.bank.model.LoanApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanApprovalRepository extends JpaRepository<LoanApproval, Long> {

    List<LoanApproval> findByAdminId(Long adminId);

    Optional<LoanApproval> findByLoanApplicationId(Long loanApplicationId);

    List<LoanApproval> findByStatus(Status status);

}