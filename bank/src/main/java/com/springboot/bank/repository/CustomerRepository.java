package com.springboot.bank.repository;

import com.springboot.bank.model.Customer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByUserEmail(String email);

    Optional<Customer> findByUserPhoneNumber(String phoneNumber);

    Optional<Customer> findByUserUsername(String username);


    List<Customer> findAllByUserIsActiveTrue(Pageable pageable);


    long countByUserIsActiveTrue();


    long countByApprovedByUserUsernameAndUserIsActiveTrue(String username);

    List<Customer> findByApprovedByUserUsernameAndUserIsActiveTrue(String username);
}