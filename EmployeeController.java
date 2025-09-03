package com.demo.Employee.controller;


	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

import com.demo.Employee.entities.Employee;
import com.demo.Employee.service.EmployeeService;

import java.util.List;

	@RestController
	@RequestMapping("/employees")
	public class EmployeeController {

	    @Autowired
	    private EmployeeService employeeService;

	    
	    public EmployeeController(EmployeeService employeeService) {
			super();
			this.employeeService = employeeService;
		}


		@PostMapping("/addemployee")
	    public ResponseEntity<String> saveEmployee(@RequestBody Employee employee) {
	    	employeeService.saveEmployee(employee);
	    	return new ResponseEntity<>("employee saved",HttpStatus.CREATED);
	    }

	    
	    @GetMapping("/listemployee")
	    public List<Employee> getAllEmployees() {
	        return employeeService.getAllEmployees();
	    }
           @GetMapping("/id")
	    public List<Employee> getEmployeesByEidDesc(){
	    	return employeeService.getEmployeesByEidDesc();
	    }
	
	}


