package com.springboot.bank.service;

import com.springboot.bank.dto.request.AdminRegisterDto;
import com.springboot.bank.dto.response.AdminResponseDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.AdminRegisterMapper;
import com.springboot.bank.mapper.AdminResponseMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class    AdminService {
    public final AdminRepository adminRepository;
    public final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(@Valid AdminRegisterDto adminRegisterDto) {
        User user = UserRegisterMapper.mapDtoToEntity(
                adminRegisterDto.name(),
                adminRegisterDto.username(),
                adminRegisterDto.password(),
                adminRegisterDto.email(),
                adminRegisterDto.phoneNumber(),
                adminRegisterDto.address(),
                UserRole.ADMIN);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user = userRepository.save(user);

        Admin admin = AdminRegisterMapper.mapDtoToEntity(adminRegisterDto);
        admin.setUser(user);

        adminRepository.save(admin);
    }

    public List<AdminResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Admin> list = adminRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(AdminResponseMapper::mapEntityToDto)
                .toList();
    }

    public AdminResponseDto getById(long id) {

        Admin admin = adminRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Admin id is invalid"));

        return AdminResponseMapper.mapEntityToDto(admin);
    }

    public AdminResponseDto getByUsername(String username) {

        Admin admin = adminRepository.findByUserUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Username is invalid"));

        return AdminResponseMapper.mapEntityToDto(admin);
    }

}
