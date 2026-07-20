package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.AdminResponseDto;
import com.springboot.bank.model.Admin;

public class AdminResponseMapper {

    public static AdminResponseDto mapEntityToDto(Admin admin) {

        return new AdminResponseDto(

                admin.getId(),

                admin.getUser().getName(),

                admin.getUser().getUsername(),

                admin.getUser().getEmail(),

                admin.getUser().getPhoneNumber(),

                admin.getUser().getAddress(),

                admin.getAdminRole()

        );

    }

}