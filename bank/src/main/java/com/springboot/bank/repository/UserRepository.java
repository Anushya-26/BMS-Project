package com.springboot.bank.repository;

import com.springboot.bank.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("""
            select u from User u where u.username = ?1 AND u.isActive = true
            """)
    Optional<User> loadUserByUsername(String loggedInUsername);
}
