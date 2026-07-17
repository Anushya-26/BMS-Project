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
import com.springboot.bank.dto.response.RepaymentResponseDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.RepaymentResponseMapper;
import com.springboot.bank.model.Repayment;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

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
    public List<RepaymentResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Repayment> list = repaymentRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(RepaymentResponseMapper::mapEntityToDto)
                .toList();

    }
    public RepaymentResponseDto getById(long id) {

        Repayment repayment = repaymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Repayment id is invalid"));

        return RepaymentResponseMapper.mapEntityToDto(repayment);

    }
    public List<RepaymentResponseDto> getByLoanApplication(Long loanApplicationId) {

        return repaymentRepository.findByLoanApplicationId(loanApplicationId)
                .stream()
                .map(RepaymentResponseMapper::mapEntityToDto)
                .toList();

    }
    public List<RepaymentResponseDto> getByStatus(Status status) {

        return repaymentRepository.findByStatus(status)
                .stream()
                .map(RepaymentResponseMapper::mapEntityToDto)
                .toList();

    }


}