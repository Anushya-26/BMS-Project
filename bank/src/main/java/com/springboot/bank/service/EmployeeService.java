package com.springboot.bank.service;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.EmployeeRegisterMapper;
import com.springboot.bank.mapper.EmployeeResponseMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.Admin;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.AdminRepository;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.EmployeeRepository;
import com.springboot.bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(EmployeeRegisterDto employeeRegisterDto, long adminId, long branchId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid adminId"));

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branchId"));

        User user = UserRegisterMapper.mapDtoToEntity(
                employeeRegisterDto.name(),
                employeeRegisterDto.username(),
                employeeRegisterDto.password(),
                employeeRegisterDto.email(),
                employeeRegisterDto.phoneNumber(),
                employeeRegisterDto.address(),
                UserRole.EMPLOYEE
        );
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        Employee employee = EmployeeRegisterMapper.mapDtoToEntity(employeeRegisterDto);
        employee.setUser(user);
        employee.setAdmin(admin);
        employee.setBranch(branch);
        employeeRepository.save(employee);
    }

    public List<EmployeeResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Employee> list = employeeRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(EmployeeResponseMapper::mapEntityToDto)
                .toList();

    }

    public EmployeeResponseDto getById(long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee id is invalid"));

        return EmployeeResponseMapper.mapEntityToDto(employee);

    }

    public List<EmployeeResponseDto> getByBranch(long branchId) {

        List<Employee> list = employeeRepository.findByBranchId(branchId);

        return list
                .stream()
                .map(EmployeeResponseMapper::mapEntityToDto)
                .toList();

    }
}
