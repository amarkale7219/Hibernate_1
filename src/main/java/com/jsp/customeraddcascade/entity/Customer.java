package com.jsp.customeraddcascade.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import com.jsp.customeraddcascade.entity.Address;
@Entity
public class Customer {
	@Id
	private int id;
	private String street;
	private String email;
	private int phone ;
	private String adderess;
	@OneToOne(cascade = CascadeType.ALL)
	private Address address;
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	public Customer(int id, String street, String email, int phone, String adderess, Address address) {
		super();
		this.id = id;
		this.street = street;
		this.email = email;
		this.phone = phone;
		this.adderess = adderess;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	public String getAdderess() {
		return adderess;
	}
	public void setAdderess(String adderess) {
		this.adderess = adderess;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}

}
