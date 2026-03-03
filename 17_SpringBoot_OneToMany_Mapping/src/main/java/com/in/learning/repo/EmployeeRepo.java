package com.in.learning.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.in.learning.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee , Integer>{

}
