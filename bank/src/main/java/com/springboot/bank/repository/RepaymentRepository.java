package com.springboot.bank.repository;

import com.springboot.bank.enums.Status;
import com.springboot.bank.model.Repayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepaymentRepository extends JpaRepository<Repayment, Long> {

    List<Repayment> findByLoanApplicationId(Long loanApplicationId);

    List<Repayment> findByStatus(Status status);

}