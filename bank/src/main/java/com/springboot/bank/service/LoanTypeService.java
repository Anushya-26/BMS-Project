package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.dto.request.LoanTypeUpdateDto;
import com.springboot.bank.dto.response.LoanTypeResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.LoanTypeRegisterMapper;
import com.springboot.bank.mapper.LoanTypeResponseMapper;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.repository.LoanTypeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanTypeService {
    private final LoanTypeRepository loanTypeRepository;
    public void register(@Valid LoanTypeRegisterDto loanTypeRegisterDto) {
        LoanType loanType = LoanTypeRegisterMapper.mapDtoToEntity(loanTypeRegisterDto);
        loanTypeRepository.save(loanType);
    }

    public List<LoanTypeResponseDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<LoanType> list = loanTypeRepository.findAllByIsActiveTrue(pageable);
        return list
                .stream()
                .map(LoanTypeResponseMapper::mapEntityToDto)
                .toList();
    }

    public LoanTypeResponseDto getById(long id) {
        LoanType loanType = loanTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Type id is invalid"));
        return LoanTypeResponseMapper.mapEntityToDto(loanType);
    }

    public LoanTypeResponseDto getByName(String name) {
        LoanType loanType = loanTypeRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Type name is invalid"));
        return LoanTypeResponseMapper.mapEntityToDto(loanType);
    }

    public void update(long id, @Valid LoanTypeUpdateDto loanTypeUpdateDto) {
        LoanType loanType = loanTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Type id is invalid"));
        loanType.setInterest(loanTypeUpdateDto.interest());
        loanType.setTensure(loanTypeUpdateDto.tensure());
        loanType.setMax_amount(loanTypeUpdateDto.max_amount());
        loanType.setMin_amount(loanTypeUpdateDto.min_amount());
        loanTypeRepository.save(loanType);
    }

    public void delete(long id) {
        LoanType loanType = loanTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan Type id is invalid"));
        loanType.setActive(false);
        loanTypeRepository.save(loanType);
    }
}