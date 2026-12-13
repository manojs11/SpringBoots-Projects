package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;
	
	private final RedisTemplate<String,Object>redisTemplate;
	
	private static final String CACHE_KEY="employees";
	
	public EmployeeService(
			EmployeeRepository employeeRepository,
			RedisTemplate<String,Object>redisTemplate) {
		this.employeeRepository=employeeRepository;
		this.redisTemplate=redisTemplate;
	}
	
	//create
	
	public Employee create(Employee employee) {
		Employee savedEmployee=
				employeeRepository.save(employee);
		
		redisTemplate.delete(CACHE_KEY);
		
		System.out.println("Employee  Created in MYSQL");
		
		return savedEmployee;
	}
	
	//Get all
	@SuppressWarnings("unchecked")
	public List<Employee>getAllEmployee(){
		
		Object cachedData=
				redisTemplate.opsForValue().get(CACHE_KEY);
		
		//CACHE HIT
		
		if(cachedData !=null) {
			System.out.println("Data Fetched From Redis CACHE");
			
			return(List<Employee>)cachedData;
		}
		
		//CACHE MISS
		
		System.out.println("Data Not Found in Redis");
		
		System.out.print("Data Fetched from MYSQL");
		
		List<Employee>employees=
				employeeRepository.findAll();
		
		//Store Mysql result in redis
		
		redisTemplate.opsForValue()
			.set(CACHE_KEY, employees);
		
		System.out.println("Data Stored in Redis Cache");
		
		return employees;
	}
	
	
	//get by id
	
	public Employee getEmployeeById(Long id) {

	    String key = "employee:" + id;

	    Object cachedData = redisTemplate.opsForValue().get(key);

	    if (cachedData != null) {

	        System.out.println(
	                "EMPLOYEE " + id + " FETCHED FROM REDIS CACHE"
	        );

	        // Redis returns JSON data as LinkedHashMap
	        if (cachedData instanceof java.util.Map) {

	            java.util.Map<?, ?> map =
	                    (java.util.Map<?, ?>) cachedData;

	            Employee employee = new Employee();

	            employee.setId(
	                    ((Number) map.get("id")).longValue()
	            );

	            employee.setName(
	                    (String) map.get("name")
	            );

	            employee.setDepartment(
	                    (String) map.get("department")
	            );

	            employee.setSalary(
	                    ((Number) map.get("salary")).doubleValue()
	            );

	            return employee;
	        }

	        return (Employee) cachedData;
	    }

	    System.out.println(
	            "EMPLOYEE " + id + " NOT FOUND IN REDIS"
	    );

	    System.out.println(
	            "EMPLOYEE " + id + " FETCHED FROM MYSQL"
	    );

	    Optional<Employee> employee =
	            employeeRepository.findById(id);

	    if (employee.isEmpty()) {
	        return null;
	    }

	    Employee result = employee.get();

	    redisTemplate.opsForValue().set(key, result);

	    System.out.println(
	            "EMPLOYEE " + id + " STORED IN REDIS CACHE"
	    );

	    return result;
	}
	 //update
	 public Employee update(
	            Long id,
	            Employee employee) {

	        Optional<Employee> existing =
	                employeeRepository.findById(id);

	        if (existing.isEmpty()) {
	            return null;
	        }

	        Employee oldEmployee = existing.get();

	        oldEmployee.setName(employee.getName());
	        oldEmployee.setDepartment(employee.getDepartment());
	        oldEmployee.setSalary(employee.getSalary());

	        Employee updated =
	                employeeRepository.save(oldEmployee);

	        // Remove old cache
	        redisTemplate.delete("employee:" + id);

	        // Also clear all employees cache
	        redisTemplate.delete(CACHE_KEY);

	        System.out.println(
	                "EMPLOYEE UPDATED IN MYSQL");

	        System.out.println(
	                "REDIS CACHE CLEARED");

	        return updated;
	    }

	    
	    // DELETE
	   
	    public boolean delete(Long id) {

	        if (!employeeRepository.existsById(id)) {
	            return false;
	        }

	        employeeRepository.deleteById(id);

	        // Remove from Redis
	        redisTemplate.delete("employee:" + id);

	        // Clear all employees cache
	        redisTemplate.delete(CACHE_KEY);

	        System.out.println(
	                "EMPLOYEE DELETED FROM MYSQL");

	        System.out.println(
	                "REDIS CACHE CLEARED");

	        return true;
	    }
	 
}
