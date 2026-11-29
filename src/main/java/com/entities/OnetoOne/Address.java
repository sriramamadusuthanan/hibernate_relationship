package com.entities.OnetoOne;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "address_table")
public class Address {
	
	@Id
	@GeneratedValue
	private int id;
	private String address;
	private long phone;
	//if you add emp obj there and make another onetoone connection it become bi direction
	//2 forien key will be generate one in emp for address and another in adres for emp
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}

	
}
