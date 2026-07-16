package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.AccountRegisterDto;
import com.springboot.bank.model.Account;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class AccountRegisterMapper {

    public static Account mapDtoToEntity(AccountRegisterDto dto) {
        Account account = new Account();
        account.setType(dto.type());
        account.setBalance(dto.balance());
        account.setStatus(dto.status());
        account.setOpenDate(Instant.now());
        return account;
    }

}