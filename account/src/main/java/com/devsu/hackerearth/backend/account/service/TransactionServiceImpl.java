package com.devsu.hackerearth.backend.account.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.dto.AccountBankStatementDto;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

import com.devsu.hackerearth.backend.account.mapper.TransactionsMapper;

import com.devsu.hackerearth.backend.account.dto.ClientResponseDto;
import com.devsu.hackerearth.backend.account.client.ClientRestClient;

import com.devsu.hackerearth.backend.account.exceptions.AccountNotFoundException;
import com.devsu.hackerearth.backend.account.exceptions.TransactionNotFoundException;
import com.devsu.hackerearth.backend.account.exceptions.InsufficientBalanceException;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionsMapper transactionsMapper;
    private final AccountRepository accountRepository;
    private final ClientRestClient clientRestClient;

    public TransactionServiceImpl(TransactionRepository transactionRepository, TransactionsMapper transactionsMapper,
            AccountRepository accountRepository, ClientRestClient clientRestClient) {
        this.transactionRepository = transactionRepository;
        this.transactionsMapper = transactionsMapper;
        this.accountRepository = accountRepository;
        this.clientRestClient = clientRestClient;
    }

    private void validateBalance(Double newBalanceAmount) {
        if (newBalanceAmount < 0) {
            throw new InsufficientBalanceException("Saldo no disponible");
        }
    }

    private Double calculatedNewBalance(Account account, Double amount) {
        return account.getInitialAmount() + amount;
    }

    private void updateAccountAmount(Account account, Double newBalanaceAmount) {
        account.setInitialAmount(newBalanaceAmount);
        accountRepository.save(account);
    }

    private void validateAccounts(List<Account> accounts) {
        if (accounts.isEmpty()) {
            throw new AccountNotFoundException("Clients has no accounts");
        }
    }

    @Override
    public List<TransactionDto> getAll() {
        return transactionRepository.findAll().stream().map(transactionsMapper::toTransactionDto)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDto getById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException("Transaction:" + id + "not found"));
        return transactionsMapper.toTransactionDto(transaction);
    }

    @Transactional
    @Override
    public TransactionDto create(TransactionDto transactionDto) {
        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(
                        () -> new AccountNotFoundException("Account:" + transactionDto.getAccountId() + "not found"));
        Double newBalanaceAccount = this.calculatedNewBalance(account, transactionDto.getAmount());
        this.validateBalance(newBalanaceAccount);
        this.updateAccountAmount(account, newBalanaceAccount);

        Transaction transaction = transactionsMapper.toTransaction(transactionDto);
        transaction.setBalance(newBalanaceAccount);
        transaction.setDate(new Date());
        transactionRepository.save(transaction);

        return transactionsMapper.toTransactionDto(transaction);
    }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {

        List<Account> accounts = accountRepository.findByClientId(clientId);
        this.validateAccounts(accounts);

        ClientResponseDto clientResponseDto = clientRestClient.getClientById(clientId);

        BankStatementDto bankStatementReport = new BankStatementDto();
        bankStatementReport.setClientName(clientResponseDto.getName());
        bankStatementReport.setClientDni(clientResponseDto.getDni());

        List<AccountBankStatementDto> accountBankStatementDtos = new ArrayList<>();

        for (Account account : accounts) {
            List<Transaction> transactions = transactionRepository.findByAccountIdAndDateBetween(account.getId(),
                    dateTransactionStart, dateTransactionEnd);
            List<TransactionDto> movments = transactions.stream().map(transactionsMapper::toTransactionDto)
                    .collect(Collectors.toList());
                    System.out.println(account);
            AccountBankStatementDto accountBankStatementDto = new AccountBankStatementDto(
                    account.getId(),
                    account.getNumber(),
                    account.getType(),
                    account.getInitialAmount(),
                    movments);

            accountBankStatementDtos.add(accountBankStatementDto);
        }
        bankStatementReport.setAccountBankStatementDto(accountBankStatementDtos);
        return List.of(bankStatementReport);
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        return null;
    }

}
