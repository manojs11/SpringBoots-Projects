package com.example.demo;

import java.util.List;

public interface EmployeeService {

	EmployeeResponse save(EmployeeRequest request);

	EmployeeResponse findById(Long id);

	List<EmployeeResponse> findByName(String name);

	List<EmployeeResponse> findByGender(String gender);

	List<EmployeeResponse> findBySalary(Double salary);

	List<EmployeeResponse> findByMaxSalary();

	List<EmployeeResponse> findByMinSalary();
}
