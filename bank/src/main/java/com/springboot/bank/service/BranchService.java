package com.springboot.bank.service;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.dto.request.BranchUpdateDto;
import com.springboot.bank.dto.response.BranchResponseDto;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.BranchRegisterMapper;
import com.springboot.bank.mapper.BranchResponseMapper;
import com.springboot.bank.model.Branch;
import com.springboot.bank.repository.BranchRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BranchService {
    private final BranchRepository branchRepository;
    private final String Branch_Id_Invalid = "Branch id is invalid";
    public void register(@Valid BranchRegisterDto branchRegisterDto) {
        Branch branch = BranchRegisterMapper.mapDtoToEntity(branchRegisterDto);
        branchRepository.save(branch);
    }

    public List<BranchResponseDto> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<Branch> list = branchRepository.findAllByIsActiveTrue(pageable);
        return list
                .stream()
                .map(BranchResponseMapper::mapEntityToDto)
                .toList();
    }

    public BranchResponseDto getById(long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Branch_Id_Invalid));
        return BranchResponseMapper.mapEntityToDto(branch);
    }

    public BranchResponseDto getByIfsc(String ifsc) {
        Branch branch = branchRepository.findByIfsc(ifsc)
                .orElseThrow(() -> new ResourceNotFoundException("IFSC code is invalid"));
        return BranchResponseMapper.mapEntityToDto(branch);
   }

    public void update(long id, BranchUpdateDto branchUpdateDto) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Branch_Id_Invalid));
        branch.setLocation(branchUpdateDto.location());
        branch.setName(branchUpdateDto.name());
        branch.setContact(branchUpdateDto.contact());
        branchRepository.save(branch);
    }

    public void delete(long id) {
        Branch branch = branchRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(Branch_Id_Invalid));
        branch.setActive(false);
        branchRepository.save(branch);
    }
}
