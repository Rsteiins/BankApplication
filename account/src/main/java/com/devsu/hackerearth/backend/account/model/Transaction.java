package com.devsu.hackerearth.backend.account.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Transaction extends Base {

	@Column(nullable = false)
	private Date date;

	@Column(nullable = false)
	private String type;

	@Column(nullable = false)
	private Double amount;

	@Column(nullable = false)
	private Double balance;

	@Column(name = "account_id", nullable = false)
	private Long accountId;
}
