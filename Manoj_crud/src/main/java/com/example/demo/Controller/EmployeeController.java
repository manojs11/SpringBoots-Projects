package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Employee;
import com.example.demo.Service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	
	public EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService=employeeService;
	}
	
	//Save
	@PostMapping("/post")
	public Employee saveEmployee(@RequestBody Employee employee) {
		return employeeService.saveEmployee(employee) ;
	}
	
	//Read All
	@GetMapping("/get")
	public List<Employee> getAllEmployees(){
		return employeeService.getAllEmployees();		
	}
	
	//Read By Id
	@GetMapping("/get/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
	}
	//Update
	@PutMapping("/put/{id}")
	public Employee upadteEmployee(
			@PathVariable Long id,
			@RequestBody Employee employee) {
		return employeeService.updateEmployee(id, employee);
	}
	//Delete
	@DeleteMapping("/delete/{id}")
	public String deleteEmployee(@PathVariable Long id) {
	    employeeService.deleteEmployee(id);
	    return "Employee deleted successfully";
	}
}



//Two types
//1.Custom type
//2.query type
