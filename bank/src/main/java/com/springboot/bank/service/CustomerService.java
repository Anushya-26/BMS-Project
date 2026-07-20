package com.springboot.bank.service;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.CustomerRegisterMapper;
import com.springboot.bank.mapper.CustomerResponseMapper;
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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public void register(@Valid CustomerRegisterDto customerRegisterDto, long branchId, long employeeId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branch id"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Employee id"));

        User user = UserRegisterMapper.mapDtoToEntity(
                customerRegisterDto.name(),
                customerRegisterDto.username(),
                customerRegisterDto.password(),
                customerRegisterDto.email(),
                customerRegisterDto.phoneNumber(),
                customerRegisterDto.address(),
                UserRole.CUSTOMER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        Customer customer = CustomerRegisterMapper.mapDtoToEntity(customerRegisterDto);
        customer.setUser(user);
        customer.setBranch(branch);
        customer.setApprovedBy(employee);
        customerRepository.save(customer);

    }
    public List<CustomerResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Customer> list = customerRepository.findAll(pageable).getContent();

        return list
                .stream()
                .map(CustomerResponseMapper::mapEntityToDto)
                .toList();

    }

    public CustomerResponseDto getById(long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer id is invalid"));

        return CustomerResponseMapper.mapEntityToDto(customer);

    }

    public CustomerResponseDto getByEmail(String email) {

        Customer customer = customerRepository.findByUserEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Email is invalid"));

        return CustomerResponseMapper.mapEntityToDto(customer);

    }
    public CustomerResponseDto getByPhoneNumber(String phoneNumber) {

        Customer customer = customerRepository.findByUserPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Phone number is invalid"));

        return CustomerResponseMapper.mapEntityToDto(customer);

    }
}
