package com.example.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@Mock
	private EmployeeRepository employeeRepository;

	@InjectMocks
	private EmployeeService employeeService;

	// =========================
	// CREATE
	// =========================

	@Test
	void createEmployee_ShouldReturnEmployee() {

		Employee employee = new Employee();

		employee.setUserName("Manoj");
		employee.setEmail("manoj@gmail.com");
		employee.setDepartment("IT");
		employee.setSalary(50000);

		when(employeeRepository.save(employee)).thenReturn(employee);

		Employee result = employeeService.createEmployee(employee);

		assertNotNull(result);

		assertEquals("Manoj", result.getUserName());

		assertEquals("manoj@gmail.com", result.getEmail());

		assertEquals("IT", result.getDepartment());

		assertEquals(50000, result.getSalary());

		verify(employeeRepository).save(employee);
	}

	// =========================
	// READ ALL
	// =========================

	@Test
	void getAllEmployees_ShouldReturnEmployees() {

		Employee employee1 = new Employee();

		employee1.setId(1L);
		employee1.setUserName("Manoj");

		Employee employee2 = new Employee();

		employee2.setId(2L);
		employee2.setUserName("Ravi");

		List<Employee> employees = Arrays.asList(employee1, employee2);

		when(employeeRepository.findAll()).thenReturn(employees);

		List<Employee> result = employeeService.getAllEmployees();

		assertNotNull(result);

		assertEquals(2, result.size());

		assertEquals("Manoj", result.get(0).getUserName());

		assertEquals("Ravi", result.get(1).getUserName());

		verify(employeeRepository).findAll();
	}

	// =========================
	// FIND BY ID
	// =========================

	@Test
	void getEmployeeById_ShouldReturnEmployee() {

		Employee employee = new Employee();

		employee.setId(1L);
		employee.setUserName("Manoj");
		employee.setEmail("manoj@gmail.com");
		employee.setDepartment("IT");
		employee.setSalary(50000);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

		Employee result = employeeService.getEmployeeById(1L);

		assertNotNull(result);

		assertEquals(1L, result.getId());

		assertEquals("Manoj", result.getUserName());

		assertEquals("manoj@gmail.com", result.getEmail());

		verify(employeeRepository).findById(1L);
	}

	// =========================
	// FIND BY ID - NOT FOUND
	// =========================

	@Test
	void getEmployeeById_ShouldThrowException_WhenNotFound() {

		when(employeeRepository.findById(100L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> employeeService.getEmployeeById(100L));

		assertEquals("Employee not found", exception.getMessage());

		verify(employeeRepository).findById(100L);
	}

	// =========================
	// UPDATE
	// =========================

	@Test
	void updateEmployee_ShouldReturnUpdatedEmployee() {

		Employee existingEmployee = new Employee();

		existingEmployee.setId(1L);
		existingEmployee.setUserName("Manoj");
		existingEmployee.setEmail("old@gmail.com");
		existingEmployee.setDepartment("IT");
		existingEmployee.setSalary(40000);

		Employee updateData = new Employee();

		updateData.setUserName("Manoj Kumar");
		updateData.setEmail("new@gmail.com");
		updateData.setDepartment("Development");
		updateData.setSalary(60000);

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(existingEmployee));

		when(employeeRepository.save(existingEmployee)).thenReturn(existingEmployee);

		Employee result = employeeService.updateEmployee(1L, updateData);

		assertNotNull(result);

		assertEquals("Manoj Kumar", result.getUserName());

		assertEquals("new@gmail.com", result.getEmail());

		assertEquals("Development", result.getDepartment());

		assertEquals(60000, result.getSalary());

		verify(employeeRepository).findById(1L);

		verify(employeeRepository).save(existingEmployee);
	}

	// =========================
	// UPDATE - NOT FOUND
	// =========================

	@Test
	void updateEmployee_ShouldThrowException_WhenNotFound() {

		Employee updateData = new Employee();

		updateData.setUserName("Manoj");
		updateData.setEmail("manoj@gmail.com");
		updateData.setDepartment("IT");
		updateData.setSalary(50000);

		when(employeeRepository.findById(100L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> employeeService.updateEmployee(100L, updateData));

		assertEquals("Employee not found", exception.getMessage());

		verify(employeeRepository).findById(100L);

		verify(employeeRepository, never()).save(any(Employee.class));
	}

	// =========================
	// DELETE
	// =========================

	@Test
	void deleteEmployee_ShouldDeleteEmployee() {

		Employee employee = new Employee();

		employee.setId(1L);
		employee.setUserName("Manoj");

		when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

		String result = employeeService.deleteEmployee(1L);

		assertEquals("Employee deleted successfully", result);

		verify(employeeRepository).findById(1L);

		verify(employeeRepository).delete(employee);
	}

	// =========================
	// DELETE - NOT FOUND
	// =========================

	@Test
	void deleteEmployee_ShouldThrowException_WhenNotFound() {

		when(employeeRepository.findById(100L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> employeeService.deleteEmployee(100L));

		assertEquals("Employee not found", exception.getMessage());

		verify(employeeRepository).findById(100L);

		verify(employeeRepository, never()).delete(any(Employee.class));
	}
}