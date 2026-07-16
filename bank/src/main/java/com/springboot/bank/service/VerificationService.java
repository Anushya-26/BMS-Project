package com.springboot.bank.service;

import com.springboot.bank.dto.request.VerificationRegisterDto;
import com.springboot.bank.mapper.VerificationRegisterMapper;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.Verification;
import com.springboot.bank.repository.EmployeeRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.VerificationRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerificationService {

    private final VerificationRepository verificationRepository;
    private final LoanApplicationRepository loanApplicationRepository;
    private final EmployeeRepository employeeRepository;

    public void register(@Valid VerificationRegisterDto verificationRegisterDto) {

        LoanApplication loanApplication = loanApplicationRepository
                .findById(verificationRegisterDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found"));

        Employee employee = employeeRepository
                .findById(verificationRegisterDto.employeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Verification verification =
                VerificationRegisterMapper.mapDtoToEntity(verificationRegisterDto);

        verification.setLoanApplication(loanApplication);
        verification.setEmployee(employee);

        verificationRepository.save(verification);
    }

}