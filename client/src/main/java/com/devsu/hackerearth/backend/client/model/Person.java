package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person extends Base {

	@Column(nullable = false, length = 50)
	private String name;

	@Column(nullable = false, length = 10)
	private String dni;

	@Column(nullable = false, length = 1)
	private String gender;

	@Column(nullable = false)
	private int age;

	@Column(nullable = false, length = 1000)
	private String address;

	@Column(nullable = false)
	private String phone;
}
