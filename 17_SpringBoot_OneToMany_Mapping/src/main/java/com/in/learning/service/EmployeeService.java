package com.in.learning.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.in.learning.entity.Employee;
import com.in.learning.repo.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;
	
	public Employee saveEmployee(Employee employee) {
		return employeeRepo.save(employee);
	}
	
	public List<Employee> getEmployees() {
		return employeeRepo.findAll();
	}
	
	public String deleteById(Integer empId) {
		employeeRepo.deleteById(empId);
		return "Employee has deleted..!!";
	}
	
}
