package com.springboot.bank.service;

import com.springboot.bank.dto.request.RepaymentRegisterDto;
import com.springboot.bank.mapper.RepaymentRegisterMapper;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.Repayment;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.RepaymentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RepaymentService {

    private final RepaymentRepository repaymentRepository;
    private final LoanApplicationRepository loanApplicationRepository;

    public void register(@Valid RepaymentRegisterDto repaymentRegisterDto) {

        LoanApplication loanApplication = loanApplicationRepository
                .findById(repaymentRegisterDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found"));

        Repayment repayment = RepaymentRegisterMapper
                .mapDtoToEntity(repaymentRegisterDto);

        repayment.setLoanApplication(loanApplication);

        repaymentRepository.save(repayment);
    }

}