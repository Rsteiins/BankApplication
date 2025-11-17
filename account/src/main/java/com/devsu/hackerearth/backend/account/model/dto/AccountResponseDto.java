package com.devsu.hackerearth.backend.account.model.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import com.devsu.hackerearth.backend.account.dto.ClientResponseDto;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDto {
    private Long id;
    private String number;
    private String type;
    private Double initialAmount;
    private Boolean isActive;
    private Long clientId;
    private ClientResponseDto client;
}
