package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanApprovalRegisterDto;
import com.springboot.bank.mapper.LoanApprovalRegisterMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.LoanApprovalRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanApprovalService {

    private final LoanApprovalRepository loanApprovalRepository;
    private final LoanApplicationRepository loanApplicationRepository;
    private final AdminRepository adminRepository;

    public void register(@Valid LoanApprovalRegisterDto loanApprovalRegisterDto) {

        LoanApplication loanApplication = loanApplicationRepository
                .findById(loanApprovalRegisterDto.loanApplicationId())
                .orElseThrow(() -> new RuntimeException("Loan Application not found"));

        Admin admin = adminRepository
                .findById(loanApprovalRegisterDto.adminId())
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        LoanApproval loanApproval =
                LoanApprovalRegisterMapper.mapDtoToEntity(loanApprovalRegisterDto);

        loanApproval.setLoanApplication(loanApplication);
        loanApproval.setAdmin(admin);

        loanApprovalRepository.save(loanApproval);
    }

}