package com.example.demo.Repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    //save
    public Employee save(Employee employee) {

        entityManager.persist(employee);

        return employee;
    }
    
    //Get All
    public List<Employee> findall(){
		String jpql="select e from Employee e";
    	return entityManager
    			.createQuery(jpql,Employee.class)
    			.getResultList();
    }

	
}