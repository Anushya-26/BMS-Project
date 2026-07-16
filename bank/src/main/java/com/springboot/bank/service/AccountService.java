package com.springboot.bank.service;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.mapper.AccountRegisterMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Customer;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;

    public void register(@Valid AccountRegisterDto accountRegisterDto) {

        Customer customer = customerRepository.findById(accountRegisterDto.customerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Branch branch = branchRepository.findById(accountRegisterDto.branchId())
                .orElseThrow(() -> new RuntimeException("Branch not found"));

        Account account = AccountRegisterMapper.mapDtoToEntity(accountRegisterDto);

        account.setCustomer(customer);
        account.setBranch(branch);

        accountRepository.save(account);
    }

}