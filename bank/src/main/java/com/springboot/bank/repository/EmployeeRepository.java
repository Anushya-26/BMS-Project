package com.springboot.bank.repository;

import com.springboot.bank.model.Employee;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.net.ContentHandler;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByBranchId(Long branchId);

    Optional<Employee> findByUserUsername(String username);

    List<Employee> findAllByUserIsActiveTrue(Pageable pageable);

    long countByUserIsActiveTrue();
}