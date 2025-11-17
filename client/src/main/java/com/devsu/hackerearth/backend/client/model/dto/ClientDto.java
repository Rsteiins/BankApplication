package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Getter
@AllArgsConstructor
public class ClientDto {

	private Long id;

	@NotBlank(message = "DNI ist required")
	@Size(min = 10, max = 10, message = "DNI must have 10 charactes")
	@Pattern(regexp = "^[0-9]+$", message = "DNI only numbers")
	private String dni;

	@NotBlank
	@Size(min = 5, max = 50, message = "name between 5-50 chars")
	@Pattern(regexp = "^[A-z a-z]+$", message = "name must be letters")
	private String name;

	@NotBlank
	@Size(min = 8, max = 1000, message = "password between 8-1000 chars")
	@Pattern(regexp = "^[A-Z a-z 0-9]+$", message = "pasword must be alphanumeric")
	private String password;

	@NotBlank
	@Pattern(regexp = "^[M|F]$", message = "gender must be F or M")
	private String gender;

	@NotNull
	@Min(value = 18, message = "must be an adult")
	private int age;

	@NotBlank
	@Size(max = 1000, message = "max 1000")
	private String address;

	@NotBlank
	@Pattern(regexp = "^[0-9]+$", message = "phone only numbers")
	private String phone;

	@NotNull
	private Boolean isActive;
}
