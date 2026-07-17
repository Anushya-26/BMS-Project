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
import com.springboot.bank.dto.response.VerificationResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.VerificationResponseMapper;
import com.springboot.bank.model.Verification;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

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
    public List<VerificationResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Verification> list = verificationRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(VerificationResponseMapper::mapEntityToDto)
                .toList();

    }
    public VerificationResponseDto getById(long id) {

        Verification verification = verificationRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Verification id is invalid"));

        return VerificationResponseMapper.mapEntityToDto(verification);

    }
    public List<VerificationResponseDto> getByEmployee(Long employeeId) {

        return verificationRepository.findByEmployeeId(employeeId)
                .stream()
                .map(VerificationResponseMapper::mapEntityToDto)
                .toList();

    }
    public VerificationResponseDto getByLoanApplication(Long loanApplicationId) {

        Verification verification = verificationRepository.findByLoanApplicationId(loanApplicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Verification not found for the given loan application"));

        return VerificationResponseMapper.mapEntityToDto(verification);

    }
}