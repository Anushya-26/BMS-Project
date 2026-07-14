package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.BranchRegisterDto;
import com.springboot.bank.model.Branch;
import org.springframework.stereotype.Component;

@Component
public class BranchRegisterMapper {
    public static Branch mapDtoToEntity(BranchRegisterDto branchRegisterDto) {
        Branch branch = new Branch();
        branch.setContact(branchRegisterDto.contact());
        branch.setName(branchRegisterDto.name());
        branch.setIfsc(branchRegisterDto.ifsc());
        branch.setLocation(branchRegisterDto.location());
        return branch;
    }
}
