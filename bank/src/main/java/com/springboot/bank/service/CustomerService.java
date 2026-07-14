package com.springboot.bank.service;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.mapper.CustomerRegisterMapper;
import com.springboot.bank.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository userRepository;
    public void register(@Valid CustomerRegisterDto userRegisterDto) {

    }
}
