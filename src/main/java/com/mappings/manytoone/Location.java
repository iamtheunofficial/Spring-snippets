package com.mappings.manytoone;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

//@Entity
public class Location {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String street1;
	private String street2;

	@ManyToOne(cascade = CascadeType.ALL)
	Company company;
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStreet1() {
		return street1;
	}

	public void setStreet1(String street1) {
		this.street1 = street1;
	}

	public String getStreet2() {
		return street2;
	}

	public void setStreet2(String street2) {
		this.street2 = street2;
	}

	public Location(String street1, String street2) {
		this.street1 = street1;
		this.street2 = street2;
	}
	
	public Location() {
		// TODO Auto-generated constructor stub
	}

	public Location(String street1, String street2, Company company) {
		super();
		this.street1 = street1;
		this.street2 = street2;
		this.company = company;
	}
	

}
