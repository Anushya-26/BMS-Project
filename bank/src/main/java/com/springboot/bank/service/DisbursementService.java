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
import com.springboot.bank.dto.response.DisbursementResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.DisbursementResponseMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
@Service
@RequiredArgsConstructor
public class DisbursementService {

    private final DisbursementRepository disbursementRepository;
    private final LoanApprovalRepository loanApprovalRepository;
    private final String invalidMsg = "Disbursement id is invalid";

    public void register(@Valid DisbursementRegisterDto disbursementRegisterDto) {
        LoanApproval loanApproval = loanApprovalRepository
                .findById(disbursementRegisterDto.loanApprovalId())
                .orElseThrow(() -> new RuntimeException("Loan Approval not found"));

        Disbursement disbursement = DisbursementRegisterMapper.mapDtoToEntity(disbursementRegisterDto);
        disbursement.setLoanApproval(loanApproval);
        disbursementRepository.save(disbursement);
    }
    public List<DisbursementResponseDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Disbursement> list = disbursementRepository.findAll(pageable).getContent();
        return list
                .stream()
                .map(DisbursementResponseMapper::mapEntityToDto)
                .toList();
    }

    public DisbursementResponseDto getById(long id) {
        Disbursement disbursement = disbursementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        return DisbursementResponseMapper.mapEntityToDto(disbursement);
    }

    public DisbursementResponseDto getByLoanApproval(Long loanApprovalId) {
        Disbursement disbursement = disbursementRepository.findByLoanApprovalId(loanApprovalId)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        return DisbursementResponseMapper.mapEntityToDto(disbursement);
    }

    public void delete(long id) {
        Disbursement disbursement = disbursementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        disbursementRepository.delete(disbursement);
    }
}