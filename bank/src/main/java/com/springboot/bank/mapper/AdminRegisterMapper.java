package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.model.Admin;
import org.springframework.stereotype.Component;

@Component
public class AdminRegisterMapper {
    public static Admin mapDtoToEntity(AdminRegisterDto adminRegisterDto) {
        Admin admin = new Admin();
        admin.setAdminRole(adminRegisterDto.adminRole());
        return admin;
    }
}
