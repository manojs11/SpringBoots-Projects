package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find by ID
    @Query("SELECT e FROM Employee e WHERE e.userId = :id")
    Optional<Employee> findEmployeeById(@Param("id") Long id);

    // Find by Name
    @Query("SELECT e FROM Employee e WHERE e.userName = :name")
    List<Employee> findEmployeeByName(@Param("name") String name);

    // Find by Gender
    @Query("SELECT e FROM Employee e WHERE e.gender = :gender")
    List<Employee> findEmployeeByGender(@Param("gender") String gender);

    // Find by exact Salary
    @Query("SELECT e FROM Employee e WHERE e.salary = :salary")
    List<Employee> findEmployeeBySalary(@Param("salary") double salary);

    // Find employees with maximum salary
    @Query("SELECT e FROM Employee e WHERE e.salary = (SELECT MAX(e2.salary) FROM Employee e2)")
    List<Employee> findByMaxSalary();

    // Find employees with minimum salary
    @Query("SELECT e FROM Employee e WHERE e.salary = (SELECT MIN(e2.salary) FROM Employee e2)")
    List<Employee> findByMinSalary();
}