package com.springboot.bank.service;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.EmployeeRegisterMapper;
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
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final BranchRepository branchRepository;
    public void register(EmployeeRegisterDto employeeRegisterDto, long adminId, long branchId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid adminId"));

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branchId"));

        User user = UserRegisterMapper.mapDtoToEntity(
                employeeRegisterDto.username(),
                employeeRegisterDto.password(),
                employeeRegisterDto.email(),
                employeeRegisterDto.phoneNumber(),
                employeeRegisterDto.address(),
                UserRole.EMPLOYEE
        );
        userRepository.save(user);

        Employee employee = EmployeeRegisterMapper.mapDtoToEntity(employeeRegisterDto);
        employee.setUser(user);
        employee.setAdmin(admin);
        employee.setBranch(branch);
        employeeRepository.save(employee);
    }
}
