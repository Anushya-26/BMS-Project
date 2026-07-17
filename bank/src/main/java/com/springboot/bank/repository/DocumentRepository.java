package com.springboot.bank.repository;

import com.springboot.bank.enums.Status;
import com.springboot.bank.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByLoanApplicationId(Long loanApplicationId);

    List<Document> findByStatus(Status status);

}