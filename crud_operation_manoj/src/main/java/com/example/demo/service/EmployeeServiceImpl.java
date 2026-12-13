package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Respository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeRepository repository; 
	public EmployeeServiceImpl(EmployeeRepository repository) {
		this.repository=repository;
	}
	
	@Override
	@Transactional
	public Employee saveData(Employee employee) {
		Employee obj=repository.save(employee);
		return obj;
	}

}
