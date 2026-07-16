package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.mapper.LoanApplicationRegisterMapper;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.repository.CustomerRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.LoanTypeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final CustomerRepository customerRepository;
    private final LoanTypeRepository loanTypeRepository;

    public void register(@Valid LoanApplicationRegisterDto loanApplicationRegisterDto) {

        Customer customer = customerRepository.findById(loanApplicationRegisterDto.customerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        LoanType loanType = loanTypeRepository.findById(loanApplicationRegisterDto.loanTypeId())
                .orElseThrow(() -> new RuntimeException("Loan Type not found"));

        LoanApplication loanApplication =
                LoanApplicationRegisterMapper.mapDtoToEntity(loanApplicationRegisterDto);

        loanApplication.setCustomer(customer);
        loanApplication.setLoanType(loanType);

        loanApplicationRepository.save(loanApplication);
    }

}