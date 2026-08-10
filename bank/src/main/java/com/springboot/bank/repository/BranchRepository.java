package com.springboot.bank.repository;

import com.springboot.bank.model.Branch;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.net.ContentHandler;
import java.util.List;
import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    Optional<Branch> findByIfsc(String ifsc);

    Optional<Branch> findByIdAndIsActiveTrue(long id);

    List<Branch> findAllByIsActiveTrue(Pageable pageable);

    long countByIsActiveTrue();
}