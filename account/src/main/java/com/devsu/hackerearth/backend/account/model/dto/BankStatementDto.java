package com.devsu.hackerearth.backend.account.model.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BankStatementDto {

	private String clientName;
	private String clientDni;
	private List<AccountBankStatementDto> AccountBankStatementDto;
}
