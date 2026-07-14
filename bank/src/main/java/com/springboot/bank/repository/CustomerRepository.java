package com.springboot.bank.repository;

import com.springboot.bank.model.Customer;
import com.springboot.bank.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
