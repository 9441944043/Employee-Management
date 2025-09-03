package com.demo.Employee.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.Employee.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

	List<Employee> findAllByOrderByEidDesc();
	
	

}
