package com.springboot.bank.service;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.mapper.AdminRegisterMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class    AdminService {
    public final AdminRepository adminRepository;
    public final UserRepository userRepository;
    public void register(@Valid AdminRegisterDto adminRegisterDto) {
        User user = UserRegisterMapper.mapDtoToEntity(adminRegisterDto.username(),
                adminRegisterDto.password(),
                adminRegisterDto.email(),
                adminRegisterDto.phoneNumber(),
                adminRegisterDto.address(),
                UserRole.ADMIN);

        user = userRepository.save(user);

        Admin admin = AdminRegisterMapper.mapDtoToEntity(adminRegisterDto);
        admin.setUser(user);

        adminRepository.save(admin);
    }
}
