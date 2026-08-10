package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanApplicationRegisterDto;
import com.springboot.bank.dto.request.LoanApplicationUpdateDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.mapper.LoanApplicationRegisterMapper;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.LoanApplication;
import com.springboot.bank.model.LoanApproval;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.repository.CustomerRepository;
import com.springboot.bank.repository.LoanApplicationRepository;
import com.springboot.bank.repository.LoanApprovalRepository;
import com.springboot.bank.repository.LoanTypeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.springboot.bank.dto.response.LoanApplicationResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanApplicationResponseMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final CustomerRepository customerRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final LoanApprovalRepository loanApprovalRepository;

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

    public List<LoanApplicationResponseDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<LoanApplication> list = loanApplicationRepository.findAllByIsActiveTrue(pageable);
        return list
                .stream()
                .map(LoanApplicationResponseMapper::mapEntityToDto)
                .toList();
    }

    public LoanApplicationResponseDto getById(long id) {
        LoanApplication loanApplication = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Application id is invalid"));
        return LoanApplicationResponseMapper.mapEntityToDto(loanApplication);
    }

    public List<LoanApplicationResponseDto> getByCustomer(Long customerId) {
        return loanApplicationRepository.findByCustomerId(customerId)
                .stream()
                .map(LoanApplicationResponseMapper::mapEntityToDto)
                .toList();
    }

    public List<LoanApplicationResponseDto> getByLoanType(Long loanTypeId) {
        return loanApplicationRepository.findByLoanTypeId(loanTypeId)
                .stream()
                .map(LoanApplicationResponseMapper::mapEntityToDto)
                .toList();
    }



    public void update(long id, @Valid LoanApplicationUpdateDto loanApplicationUpdateDto) {
        LoanApplication loanApplication = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Application id is invalid"));
        loanApplication.setLoanAmount(loanApplicationUpdateDto.loanAmount());
        loanApplication.setPurpose(loanApplication.getPurpose());
        loanApplicationRepository.save(loanApplication);
    }

    public void delete(long id) {
        LoanApplication loanApplication = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Application id is invalid"));
        LoanApproval loanApproval=  loanApprovalRepository.findByLoanApplicationId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Approval for this loan application id is missing"));
        loanApproval.setStatus(Status.FAILURE);
        loanApplication.setActive(false);
        loanApprovalRepository.save(loanApproval);
        loanApplicationRepository.save(loanApplication);
    }


    public List<LoanApplicationResponseDto> getByUsername(String username) {
        List<LoanApplication> loanApplication = loanApplicationRepository.getByUsername(username);
        return loanApplication.stream()
                .map(LoanApplicationResponseMapper :: mapEntityToDto)
                .toList();
    }

    public void updateApproval(long id) {
        LoanApplication loanApplication = loanApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Application id is invalid"));
        LoanApproval loanApproval=  loanApprovalRepository.findByLoanApplicationId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Approval for this loan application id is missing"));
        loanApproval.setStatus(Status.SUCCESS);
        loanApplication.setActive(false);
        loanApprovalRepository.save(loanApproval);

    }
}