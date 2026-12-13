package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    
    @PostMapping
    public EmployeeResponse save(
            @RequestBody EmployeeRequest request) {

        return service.save(request);
    }

   
    @GetMapping("/{id}")
    public EmployeeResponse findById(
            @PathVariable Long id) {

        return service.findById(id);
    }

    
    @GetMapping("/name/{name}")
    public List<EmployeeResponse> findByName(
            @PathVariable String name) {

        return service.findByName(name);
    }

    @GetMapping("/gender/{gender}")
    public List<EmployeeResponse> findByGender(
            @PathVariable String gender) {

        return service.findByGender(gender);
    }

    
    @GetMapping("/salary/{salary}")
    public List<EmployeeResponse> findBySalary(
            @PathVariable Double salary) {

        return service.findBySalary(salary);
    }

    @GetMapping("/max-salary")
    public List<EmployeeResponse> findByMaxSalary() {

        return service.findByMaxSalary();
    }

    
    @GetMapping("/min-salary")
    public List<EmployeeResponse> findByMinSalary() {

        return service.findByMinSalary();
    }
}