package com.demo.Employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Employee.entities.Employee;
import com.demo.Employee.repository.EmployeeRepository;
@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;
	
	 public EmployeeService(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}
	public Employee saveEmployee(Employee employee) {
		 return employeeRepository.save(employee);
	    }
	        public List<Employee> getAllEmployees() {
	            return employeeRepository.findAll();
	        }
	           public List<Employee> getEmployeesByEidDesc(){
	        	   return employeeRepository.findAllByOrderByEidDesc();
	        		   
	        	   }
	           }

	       
	        
	        


