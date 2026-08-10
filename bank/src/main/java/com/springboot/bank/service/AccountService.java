package com.springboot.bank.service;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.dto.request.AccountUpdateDto;
import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.enums.AccountType;
import com.springboot.bank.enums.Status;
import com.springboot.bank.exception.ResourceNotFoundException;
import com.springboot.bank.mapper.AccountRegisterMapper;
import com.springboot.bank.mapper.AccountResponseMapper;
import com.springboot.bank.model.Account;
import com.springboot.bank.model.Branch;
import com.springboot.bank.model.Customer;
import com.springboot.bank.repository.AccountRepository;
import com.springboot.bank.repository.BranchRepository;
import com.springboot.bank.repository.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final BranchRepository branchRepository;
    private static final String ACCOUNT_ID_INVALID = "Account id is invalid";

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

    public List<AccountResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        List<Account> list = accountRepository.findByIsActiveTrue(pageable).getContent();

        return list.stream()
                .map(AccountResponseMapper::mapEntityToDto)
                .toList();
    }

    public AccountResponseDto getById(long id) {
        Account account = accountRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(ACCOUNT_ID_INVALID));
        return AccountResponseMapper.mapEntityToDto(account);
    }

    public List<AccountResponseDto> getByCustomer(Long customerId) {
        return accountRepository.findByCustomerId(customerId)
                .stream()
                .map(AccountResponseMapper::mapEntityToDto)
                .toList();
    }

    public List<AccountResponseDto> getByStatus(Status status) {
        return accountRepository.findByStatus(status)
                .stream()
                .map(AccountResponseMapper::mapEntityToDto)
                .toList();
    }

    public List<AccountResponseDto> getByType(AccountType accountType) {
        return accountRepository.findByType(accountType)
                .stream()
                .map(AccountResponseMapper::mapEntityToDto)
                .toList();
    }

    public void update(Long id, AccountUpdateDto accountUpdateDto) {
        Account account = accountRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(ACCOUNT_ID_INVALID));
        account.setStatus(accountUpdateDto.status());
        account.setType(accountUpdateDto.type());
        accountRepository.save(account);
    }
    public void delete(Long id) {
        Account account = accountRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException(ACCOUNT_ID_INVALID));

        account.setActive(false);
        accountRepository.save(account);
    }
}
