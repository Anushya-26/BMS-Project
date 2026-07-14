package com.springboot.bank.service;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.mapper.BranchRegisterMapper;
import com.springboot.bank.model.Branch;
import com.springboot.bank.repository.BranchRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BranchService {
    private final BranchRepository branchRepository;

    public void register(@Valid BranchRegisterDto branchRegisterDto) {
        Branch branch = BranchRegisterMapper.mapDtoToEntity(branchRegisterDto);
        branchRepository.save(branch);
    }
}
