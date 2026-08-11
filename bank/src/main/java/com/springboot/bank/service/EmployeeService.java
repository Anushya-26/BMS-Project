package com.springboot.bank.service;

import com.springboot.bank.dto.request.EmployeeRegisterDto;
import com.springboot.bank.dto.request.EmployeeUpdateDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.dto.response.EmployeeResponseDto;
import com.springboot.bank.dto.response.EmployeeStatDto;
import com.springboot.bank.enums.Status;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.CustomerResponseMapper;
import com.springboot.bank.mapper.EmployeeRegisterMapper;
import com.springboot.bank.mapper.EmployeeResponseMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.*;
import com.springboot.bank.repository.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder passwordEncoder;
    private final CustomerRepository customerRepository;
    private final LoanApprovalRepository loanApprovalRepository;
    private final DocumentRepository documentRepository;
    private final String invalidMsg = "Employee id is invalid";
    @Transactional
    public void register(EmployeeRegisterDto employeeRegisterDto, long adminId, long branchId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid adminId"));

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branchId"));
        if(userRepository.existsByUsername(employeeRegisterDto.username()))
                throw new ResourceNotFoundException("Username already exists");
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
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        List<Employee> list = employeeRepository.findAllByUserIsActiveTrue(pageable);
        return list
                .stream()
                .map(EmployeeResponseMapper::mapEntityToDto)
                .toList();
    }

    public EmployeeResponseDto getById(long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        return EmployeeResponseMapper.mapEntityToDto(employee);
    }

    public List<EmployeeResponseDto> getByBranch(long branchId) {
        List<Employee> list = employeeRepository.findByBranchId(branchId);
        return list
                .stream()
                .map(EmployeeResponseMapper::mapEntityToDto)
                .toList();
    }
    
    public void update(long id, @Valid EmployeeUpdateDto employeeUpdateDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        employee.getUser().setName(employeeUpdateDto.name());
        employee.getUser().setPhoneNumber(employeeUpdateDto.phoneNumber());
        employee.getUser().setEmail(employeeUpdateDto.email());
        employee.getUser().setAddress(employeeUpdateDto.address());
        employee.setDesignation(employeeUpdateDto.designation());
        employee.setDepartment(employeeUpdateDto.department());
        employee.setSalary(employeeUpdateDto.salary());
        employeeRepository.save(employee);
    }


    public void delete(long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        employee.getUser().setActive(false);
        employeeRepository.save(employee);   
    }

    public EmployeeResponseDto getByUsername(String username) {
        Employee employee= employeeRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username is invalid"));
        return EmployeeResponseMapper.mapEntityToDto(employee);
    }

    public EmployeeStatDto getStats(String username) {
        long assignedCustomers = customerRepository.countByApprovedByUserUsernameAndUserIsActiveTrue(username);
        long pendingLoans = loanApprovalRepository.countByStatus(Status.PROCESSING);
        long approvedLoans = loanApprovalRepository.countByStatus(Status.SUCCESS);
        long pendingVerifications = (documentRepository.findByStatus(Status.PROCESSING)).size();
        return new EmployeeStatDto(
                assignedCustomers,
                pendingLoans,
                pendingVerifications,
                approvedLoans);
    }
    public List<CustomerResponseDto> getAssignedCustomer(String username) {
        List<Customer> list = customerRepository.findByApprovedByUserUsernameAndUserIsActiveTrue(username);
        return list.stream()
                .map(CustomerResponseMapper :: mapEntityToDto)
                .toList();

    }
}
