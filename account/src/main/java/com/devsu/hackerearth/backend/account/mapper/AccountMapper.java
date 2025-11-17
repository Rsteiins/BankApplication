package com.devsu.hackerearth.backend.account.mapper;

import com.devsu.hackerearth.backend.account.model.dto.AccountResponseDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;

import org.springframework.stereotype.Component;

import com.devsu.hackerearth.backend.account.model.Account;

@Component
public class AccountMapper {

    public AccountDto toAccountDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getNumber(),
                account.getType(),
                account.getInitialAmount(),
                account.getIsActive(),
                account.getClientId());
    }

    public AccountResponseDto toAccountResponseDto(Account account) {
        return new AccountResponseDto(
                account.getId(),
                account.getNumber(),
                account.getType(),
                account.getInitialAmount(),
                account.getIsActive(),
                account.getClientId(),
                null);
    }

    public Account toAccount(AccountDto accountDto) {
        return new Account(
                accountDto.getNumber(),
                accountDto.getType(),
                accountDto.getInitialAmount(),
                accountDto.getIsActive(),
                accountDto.getClientId());
    }

    public void updateAmountAccount(Account account, AccountDto accountDto) {
        account.setInitialAmount(accountDto.getInitialAmount());
    }

    public void updateAccountStatus(Account account, PartialAccountDto partialAccountDto) {
        account.setIsActive(partialAccountDto.getIsActive());
    }

}
