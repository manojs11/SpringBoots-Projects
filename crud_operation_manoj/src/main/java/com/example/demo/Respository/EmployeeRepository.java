package com.example.demo.Respository;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class EmployeeRepository {
	
	@PersistenceContext
	private EntityManager entitymanager;
	
	public Employee save(Employee employee) {
		entitymanager.persist(employee);
		return employee;
		
	}

}
