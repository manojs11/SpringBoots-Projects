package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	// CREATE
	public Employee createEmployee(Employee employee) {

		return employeeRepository.save(employee);
	}

	// READ ALL
	public List<Employee> getAllEmployees() {

		return employeeRepository.findAll();
	}

	// READ BY ID / FIND BY ID
	public Employee getEmployeeById(Long id) {

		return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	// UPDATE
	public Employee updateEmployee(Long id, Employee employee) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		existingEmployee.setUserName(employee.getUserName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setDepartment(employee.getDepartment());
		existingEmployee.setSalary(employee.getSalary());

		return employeeRepository.save(existingEmployee);
	}

	// DELETE
	public String deleteEmployee(Long id) {

		Employee existingEmployee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found"));

		employeeRepository.delete(existingEmployee);

		return "Employee deleted successfully";
	}
}