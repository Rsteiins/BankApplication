package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.devsu.hackerearth.backend.account.model.enums.TransactionType;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {

	private Long id;

	private Date date;

	@NotBlank
	private String type;

	@NotNull
	private Double amount;

	private Double balance;

	@NotNull
	private Long accountId;
}
