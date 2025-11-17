package com.devsu.hackerearth.backend.account.mapper;

import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.devsu.hackerearth.backend.account.model.Transaction;

@Component
public class TransactionsMapper {

    public Transaction toTransaction(TransactionDto transactionDto) {
        Transaction transaction = new Transaction();
        this.toTransactionPartial(transaction, transactionDto);
        return transaction;
    }

    public TransactionDto toTransactionDto(Transaction transaction) {
        return new TransactionDto(
                transaction.getId(),
                transaction.getDate(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getBalance(),
                transaction.getAccountId());
    }

    public void toTransactionPartial(Transaction transaction, TransactionDto transactionDto) {
        transaction.setType(transactionDto.getType());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setAccountId(transactionDto.getAccountId());
    }
}
