package com.springboot.bank.service;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.CustomerRegisterMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Customer;
import com.springboot.bank.model.Employee;
import com.springboot.bank.model.User;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.CustomerRepository;
import com.springboot.bank.repository.EmployeeRepository;
import com.springboot.bank.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public void register(@Valid CustomerRegisterDto customerRegisterDto, long branchId, long employeeId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branch id"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Employee id"));

        User user = UserRegisterMapper.mapDtoToEntity(customerRegisterDto.username(),
                customerRegisterDto.password(),
                customerRegisterDto.email(),
                customerRegisterDto.phoneNumber(),
                customerRegisterDto.address(),
                UserRole.CUSTOMER);
        userRepository.save(user);

        Customer customer = CustomerRegisterMapper.mapDtoToEntity(customerRegisterDto);
        customer.setUser(user);
        customer.setBranch(branch);
        customer.setApprovedBy(employee);
        customerRepository.save(customer);

    }
}
