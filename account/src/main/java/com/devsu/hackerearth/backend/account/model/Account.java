package com.devsu.hackerearth.backend.account.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account extends Base {

    @Column(nullable = false, length = 25)
    private String number;

    @Column(nullable = false, length = 15)
    private String type;

    @Column(nullable = false)
    private Double initialAmount;

    @Column(nullable = false)
    private Boolean isActive;

    @Column(name = "client_id", nullable = false)
    private Long clientId;
}
