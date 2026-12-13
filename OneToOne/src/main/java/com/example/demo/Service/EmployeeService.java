package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // GET ALL
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // GET BY ID
    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepository.findById(id);
    }

    // UPDATE
    public Employee updateEmployee(int id, Employee employee) {

        Employee existingEmployee =
                employeeRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Employee not found"));

        existingEmployee.setEmpName(employee.getEmpName());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setProfile(employee.getProfile());

        return employeeRepository.save(existingEmployee);
    }

    // DELETE
    public void deleteEmployee(int id) {

        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }

        employeeRepository.deleteById(id);
    }
}