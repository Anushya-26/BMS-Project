package com.springboot.bank.service;

import com.springboot.bank.dto.request.LoanTypeRegisterDto;
import com.springboot.bank.mapper.LoanTypeRegisterMapper;
import com.springboot.bank.model.LoanType;
import com.springboot.bank.repository.LoanTypeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanTypeService {

    private final LoanTypeRepository loanTypeRepository;

    public void register(@Valid LoanTypeRegisterDto loanTypeRegisterDto) {

        LoanType loanType = LoanTypeRegisterMapper.mapDtoToEntity(loanTypeRegisterDto);

        loanTypeRepository.save(loanType);

    }

}