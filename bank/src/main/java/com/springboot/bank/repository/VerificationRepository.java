package com.springboot.bank.repository;

import com.springboot.bank.model.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VerificationRepository extends JpaRepository<Verification, Long> {

    List<Verification> findByEmployeeId(Long employeeId);

    Optional<Verification> findByLoanApplicationId(Long loanApplicationId);

}