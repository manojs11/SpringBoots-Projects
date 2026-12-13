package com.example.demo.Repository;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Employee save(Employee employee) {
        entityManager.persist(employee);
        return employee;
    }
}
