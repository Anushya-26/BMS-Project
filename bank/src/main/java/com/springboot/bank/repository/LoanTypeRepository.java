package com.springboot.bank.repository;

import com.springboot.bank.model.LoanType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.net.ContentHandler;
import java.util.List;
import java.util.Optional;

public interface LoanTypeRepository extends JpaRepository<LoanType, Long> {

    Optional<LoanType> findByName(String name);

    List<LoanType> findAllByIsActiveTrue(Pageable pageable);
}