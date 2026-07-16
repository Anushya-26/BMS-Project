package com.springboot.bank.mapper;

import com.springboot.bank.dto.request.TransactionRegisterDto;
import com.springboot.bank.model.Transaction;

public class TransactionRegisterMapper {

    public static Transaction mapDtoToEntity(TransactionRegisterDto dto) {

        Transaction transaction = new Transaction();

        transaction.setAmount(dto.amount());
        transaction.setTransactionType(dto.transactionType());
        transaction.setTransactionMode(dto.transactionMode());
        transaction.setDescription(dto.description());

        return transaction;
    }

}