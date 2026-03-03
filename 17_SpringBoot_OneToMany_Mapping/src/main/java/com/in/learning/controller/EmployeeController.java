package com.in.learning.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.in.learning.entity.Employee;
import com.in.learning.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	
	@PostMapping("/save-employee")
	public ResponseEntity<?> createEmployee(@RequestBody Employee employee) {
		Employee saveEmployee = service.saveEmployee(employee);
		return new ResponseEntity<>(saveEmployee , HttpStatus.CREATED);
	}
	
	@GetMapping("/get-employees")
	public ResponseEntity<?> getAllEmployee() {
		List<Employee> employees = service.getEmployees();
		return new ResponseEntity<>(employees , HttpStatus.OK);
	}
	
	@DeleteMapping("/delete-employee/{empId}")
	public ResponseEntity<?> deleteEmployeeById(@PathVariable Integer empId) {
		String deleteById = service.deleteById(empId);
		return new ResponseEntity<>(deleteById , HttpStatus.OK);
	}
	
}
