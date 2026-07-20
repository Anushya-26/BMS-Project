package com.springboot.bank.service;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.exception.InvalidCredentialsException;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getUserDetails(String loggedInUsername) {
        return userRepository.loadUserByUsername(loggedInUsername)
                .orElseThrow(()-> new InvalidCredentialsException("Login Denied"));
    }
}
