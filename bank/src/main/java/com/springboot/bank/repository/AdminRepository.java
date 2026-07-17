package com.springboot.bank.repository;

import com.springboot.bank.model.Admin;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Page<Admin> findAll(Pageable pageable);

    Optional<Admin> findByUserUsername(String username);

}