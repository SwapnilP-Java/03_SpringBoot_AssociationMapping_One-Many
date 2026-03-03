package com.in.learning.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

// One-Many relationship example -> One employee can have multiple address

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer empId;
	private String name;
	private Double salary;
	
	@JsonManagedReference
	@OneToMany(mappedBy = "emp", cascade = CascadeType.ALL , fetch =  FetchType.EAGER)
	private List<Address> addr;
	
	// ✅ Helper Method (VERY IMPORTANT)
    public void addAddress(Address address) {
        addr.add(address);        // add to list
        address.setEmp(this);     // set parent reference
    }
	
	public List<Address> getAddr() {
		return addr;
	}

	public void setAddr(List<Address> addr) {
		this.addr = addr;
	}

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

}
