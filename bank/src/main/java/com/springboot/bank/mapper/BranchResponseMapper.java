package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.BranchResponseDto;
import com.springboot.bank.model.Branch;

public class BranchResponseMapper {

    public static BranchResponseDto mapEntityToDto(Branch branch) {

        return new BranchResponseDto(

                branch.getId(),

                branch.getName(),

                branch.getLocation(),

                branch.getIfsc(),

                branch.getContact()

        );

    }

}