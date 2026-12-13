package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Employee;
import com.example.demo.service.EmployeeService;

@RestController
@RequestMapping("/api")
public  class EmployeeController {

	public final EmployeeService service ;
	EmployeeController(EmployeeService service) {
		this.service=service;
	}
	
	@PostMapping("/post")
	public Employee saveUser(@RequestBody Employee employee) {
		return service.saveData(employee);
	}

	
}
