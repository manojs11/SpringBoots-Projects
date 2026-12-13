package com.example.demo.service;

import java.util.List;

import com.example.demo.Model.Employee;

public interface EmployeeService {

    Employee saveData(Employee employee);
    
    List<Employee>getAllEmployees();
}