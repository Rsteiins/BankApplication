package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import javax.validation.constraints.Min;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import com.devsu.hackerearth.backend.account.model.enums.AccountType;

@Data
@AllArgsConstructor
@Getter
@Setter
public class AccountDto {

	@NotNull
	private Long id;

	@NotBlank
	@Size(min = 10, max = 10, message = "Account must have 10 charactes")
	@Pattern(regexp = "^[0-9]+$", message = "Account must be only numbers")
	private String number;

	@NotBlank
	private String type;

	@NotNull
	@Min(value = 200, message = "initial amount")
	private Double initialAmount;

	@NotNull
	private Boolean isActive;

	@NotNull
	private Long clientId;
}
