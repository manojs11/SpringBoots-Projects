package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequest request) {

        Employee obj = Employee.builder()
                .userName(request.getUserName())
                .gender(request.getGender())
                .salary(request.getSalary())
                .build();

        return obj;
    }

    public EmployeeResponse toResponse(Employee employee) {

        return new EmployeeResponse(
                employee.getUserName().toUpperCase(),
                employee.getGender(),
                employee.getSalary()
        );
    }
}