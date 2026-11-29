package com.entities.OnetoOne;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="employee_table")
public class Employees {

	@Id
	@GeneratedValue
	private int id;
	private String name;
	
	//one to one relationship
	@OneToOne(targetEntity=Address.class,cascade=CascadeType.ALL)
	private Address adrs;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getAdrs() {
		return adrs;
	}
	public void setAdrs(Address adrs) {
		this.adrs = adrs;
	}
	
	
	
}
