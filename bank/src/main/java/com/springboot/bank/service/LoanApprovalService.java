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
import com.springboot.bank.dto.response.LoanApprovalResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanApprovalResponseMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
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
    public List<LoanApprovalResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<LoanApproval> list = loanApprovalRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(LoanApprovalResponseMapper::mapEntityToDto)
                .toList();

    }
    public LoanApprovalResponseDto getById(long id) {

        LoanApproval loanApproval = loanApprovalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan Approval id is invalid"));

        return LoanApprovalResponseMapper.mapEntityToDto(loanApproval);

    }
    public List<LoanApprovalResponseDto> getByAdmin(Long adminId) {

        return loanApprovalRepository.findByAdminId(adminId)
                .stream()
                .map(LoanApprovalResponseMapper::mapEntityToDto)
                .toList();

    }
    public LoanApprovalResponseDto getByLoanApplication(Long loanApplicationId) {

        LoanApproval loanApproval = loanApprovalRepository.findByLoanApplicationId(loanApplicationId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan Approval not found"));

        return LoanApprovalResponseMapper.mapEntityToDto(loanApproval);

    }
    public List<LoanApprovalResponseDto> getByStatus(Status status) {

        return loanApprovalRepository.findByStatus(status)
                .stream()
                .map(LoanApprovalResponseMapper::mapEntityToDto)
                .toList();

    }

    public List<LoanApprovalResponseDto> getPendingApproval(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        List<LoanApproval> list = loanApprovalRepository.fetchPendingApproval(pageable);
        return list.stream()
                .map(LoanApprovalResponseMapper::mapEntityToDto)
                .toList();
    }

    public List<LoanApprovalResponseDto> getApprovedLoan(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        List<LoanApproval> list = loanApprovalRepository.fetchApprovedLoan(pageable);
        return list.stream()
                .map(LoanApprovalResponseMapper::mapEntityToDto)
                .toList();
    }
}