package com.springboot.bank.service;

import com.springboot.bank.dto.request.DisbursementRegisterDto;
import com.springboot.bank.mapper.DisbursementRegisterMapper;
import com.springboot.bank.model.Disbursement;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.repository.DisbursementRepository;
import com.springboot.bank.repository.LoanApprovalRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DisbursementService {

    private final DisbursementRepository disbursementRepository;
    private final LoanApprovalRepository loanApprovalRepository;

    public void register(@Valid DisbursementRegisterDto disbursementRegisterDto) {

        LoanApproval loanApproval = loanApprovalRepository
                .findById(disbursementRegisterDto.loanApprovalId())
                .orElseThrow(() -> new RuntimeException("Loan Approval not found"));

        Disbursement disbursement =
                DisbursementRegisterMapper.mapDtoToEntity(disbursementRegisterDto);

        disbursement.setLoanApproval(loanApproval);

        disbursementRepository.save(disbursement);
    }

}