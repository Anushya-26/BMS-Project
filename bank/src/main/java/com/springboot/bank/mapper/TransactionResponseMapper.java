package com.springboot.bank.mapper;

import com.springboot.bank.dto.response.TransactionResponseDto;
import com.springboot.bank.model.Transaction;

public class TransactionResponseMapper {

    public static TransactionResponseDto mapEntityToDto(Transaction transaction) {

        return new TransactionResponseDto(

                transaction.getId(),

                transaction.getTransactionDate(),

                transaction.getAmount(),

                transaction.getTransactionType(),

                transaction.getTransactionMode(),

                transaction.getDescription(),

                transaction.getAccount().getId()

        );

    }

}