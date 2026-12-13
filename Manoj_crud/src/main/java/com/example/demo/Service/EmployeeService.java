package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class EmployeeService {
 
	public EmployeeRepository employeeRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository=employeeRepository;
	}
	//Save 
	public Employee saveEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
	//getAll 
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();		
	}
	
	//get by id
	public Employee getEmployeeById(Long id){
		return employeeRepository.findById(id).orElse(null);
	}
	
	//Update
	public Employee updateEmployee(Long id,Employee employee) {
		Employee existingEmployee = employeeRepository.findById(id).orElse(null);
		
		if(existingEmployee==null) {
			return(null);
		}
		existingEmployee.setName(employee.getName());
		existingEmployee.setDepartment(employee.getDepartment());
		return employeeRepository.save(existingEmployee);
	}
	
	//Delete
	public void deleteEmployee(Long id) {

	    employeeRepository.deleteById(id);
	}
	
} 
