package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.AccountResponseDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.dto.ClientResponseDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

import com.devsu.hackerearth.backend.account.mapper.AccountMapper;

import com.devsu.hackerearth.backend.account.exceptions.AccountNotFoundException;

import com.devsu.hackerearth.backend.account.client.ClientRestClient;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final AccountMapper accountMapper;

    private final ClientRestClient clientRestClient;

    public AccountServiceImpl(AccountRepository accountRepository, AccountMapper accountMapper,
            ClientRestClient clientRestClient) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
        this.clientRestClient = clientRestClient;
    }

    private ClientResponseDto getClientDataMs(Long id) {
        ClientResponseDto clientResponseDto = clientRestClient.getClientById(id);
        return clientResponseDto;
    }

    private Account findAccountOrThrowNotFound(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account:" + id + "not found"));
        return account;
    }

    private AccountResponseDto mapClientToAccount(Account account) {
        AccountResponseDto accountResponseDto = accountMapper.toAccountResponseDto(account);
        ClientResponseDto clientResponseDto = this.getClientDataMs(account.getClientId());
        accountResponseDto.setClient(clientResponseDto);
        return accountResponseDto;
    }

    @Override
    public List<AccountResponseDto> getAll() {
        return accountRepository.findAll().stream().map(
                account -> {
                    return this.mapClientToAccount(account);
                }).collect(Collectors.toList());
    }

    @Override
    public AccountResponseDto getById(Long id) {
        Account account = this.findAccountOrThrowNotFound(id);
        return this.mapClientToAccount(account);
    }

    @Override
    public AccountResponseDto create(AccountDto accountDto) {
        ClientResponseDto clientResponseDto = this.getClientDataMs(accountDto.getClientId());
        Account account = accountMapper.toAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        AccountResponseDto accountResponseDto = accountMapper.toAccountResponseDto(savedAccount);
        accountResponseDto.setClient(clientResponseDto);
        return accountResponseDto;
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        Account account = this.findAccountOrThrowNotFound(accountDto.getId());
        accountMapper.updateAmountAccount(account, accountDto);
        Account accountUpdated = accountRepository.save(account);
        return accountMapper.toAccountDto(accountUpdated);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        Account account = this.findAccountOrThrowNotFound(id);
        accountMapper.updateAccountStatus(account, partialAccountDto);
        Account accountUpdated = accountRepository.save(account);
        return accountMapper.toAccountDto(accountUpdated);
    }

    @Override
    public void deleteById(Long id) {
        Account account = this.findAccountOrThrowNotFound(id);
        accountRepository.delete(account);
    }

}
