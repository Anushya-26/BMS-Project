package com.springboot.bank.service;

import com.springboot.bank.dto.request.CustomerRegisterDto;
import com.springboot.bank.dto.request.CustomerUpdateDto;
import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.dto.response.CustomerResponseDto;
import com.springboot.bank.enums.UserRole;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.AccountResponseMapper;
import com.springboot.bank.mapper.CustomerRegisterMapper;
import com.springboot.bank.mapper.CustomerResponseMapper;
import com.springboot.bank.mapper.UserRegisterMapper;
import com.springboot.bank.model.*;
import com.springboot.bank.repository.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccountRepository accountRepository;
    private final String invalidMsg = "Customer id is invalid";

    @Transactional
    public void register(@Valid CustomerRegisterDto customerRegisterDto, long branchId, long employeeId) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid branch id"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Invalid Employee id"));
        if(userRepository.existsByUsername(customerRegisterDto.username()))
            throw new ResourceNotFoundException("Username already exists");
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
        List<Customer> list = customerRepository.findAllByUserIsActiveTrue(pageable);
        return list
                .stream()
                .map(CustomerResponseMapper::mapEntityToDto)
                .toList();
    }

    public CustomerResponseDto getById(long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        return CustomerResponseMapper.mapEntityToDto(customer);
    }

    public CustomerResponseDto getByEmail(String email) {
        Customer customer = customerRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Email is invalid"));
        return CustomerResponseMapper.mapEntityToDto(customer);
    }
    public CustomerResponseDto getByPhoneNumber(String phoneNumber) {
        Customer customer = customerRepository.findByUserPhoneNumber(phoneNumber)
                .orElseThrow(() ->new ResourceNotFoundException("Phone number is invalid"));
        return CustomerResponseMapper.mapEntityToDto(customer);
    }

    public void update(long id, CustomerUpdateDto customerUpdateDto) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException(invalidMsg));
        customer.getUser().setName(customerUpdateDto.name());
        customer.getUser().setPhoneNumber(customerUpdateDto.phoneNumber());
        customer.getUser().setEmail(customerUpdateDto.email());
        customer.setOccupation(customerUpdateDto.occupation());
        customer.getUser().setAddress(customerUpdateDto.address());
        customer.setDob(customerUpdateDto.dob());

        customerRepository.save(customer);
    }
    public void delete(long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(invalidMsg));
        customer.getUser().setActive(false);
        customerRepository.save(customer);
    }

    public CustomerResponseDto getByUsername(String username) {
        Customer customer = customerRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username is invalid"));
        return CustomerResponseMapper.mapEntityToDto(customer);
    }

    public List<AccountResponseDto> getAccountByUsername(String username) {
        Customer customer = customerRepository.findByUserUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username is invalid"));
        List<Account> account = accountRepository.findByCustomerId(customer.getId());
        return account.stream()
                .map(AccountResponseMapper :: mapEntityToDto)
                .toList();
    }

    public void registerCustomer(@Valid CustomerRegisterDto customerRegisterDto) {
        if(userRepository.existsByUsername(customerRegisterDto.username()))
            throw new ResourceNotFoundException("Username already exists");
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
        customerRepository.save(customer);

    }
}
