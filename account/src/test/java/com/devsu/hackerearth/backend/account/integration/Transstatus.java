package com.devsu.hackerearth.backend.account.integration;

import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.enums.TransactionType;

import com.devsu.hackerearth.backend.account.repository.AccountRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class Transstatus {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @Autowired
        private AccountRepository accountRepository;

        @Test
        void createTransactionIntegrationTest() throws Exception {

                Account account = new Account();
                account.setNumber("2222222222");
                account.setType("SAVINGS");
                account.setInitialAmount(100.00);
                account.setIsActive(true);
                account.setClientId(1L);

                account = accountRepository.save(account);

                Long accountId = account.getId();

                TransactionDto transactionDto = new TransactionDto(
                                null,
                                null,
                                "WITHDRAW",
                                -10.00,
                                null,
                                accountId);

                mockMvc.perform(
                                post("/api/transactions")
                                                .contentType(MediaType.APPLICATION_JSON)
                                                .content(objectMapper.writeValueAsString(transactionDto)))
                                .andExpect(status().isCreated());

        }
}
