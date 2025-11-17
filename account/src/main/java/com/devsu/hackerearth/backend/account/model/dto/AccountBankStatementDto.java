package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountBankStatementDto {
    private Long accountId;
    private String number;
    private String type;
    private Double balance;
    private List<TransactionDto> movments;
}
