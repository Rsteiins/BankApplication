package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "clients") // i guess
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client extends Person {
	@Column(nullable = false, length = 1000)
	private String password;

	@Column(nullable = false)
	private Boolean isActive;
}
