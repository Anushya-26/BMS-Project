package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.AccountResponseDto;
import com.springboot.bank.model.Account;

public class AccountResponseMapper {

    public static AccountResponseDto mapEntityToDto(Account account) {

        return new AccountResponseDto(

                account.getId(),

                account.getType(),

                account.getBalance(),

                account.getOpenDate(),

                account.getStatus(),

                account.getCustomer().getId(),

                account.getCustomer().getUser().getUserName(),

                account.getBranch().getId(),

                account.getBranch().getName()

        );

    }

}