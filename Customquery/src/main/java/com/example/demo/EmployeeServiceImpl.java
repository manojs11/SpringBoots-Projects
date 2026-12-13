package com.example.demo;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository repository;

	private final EmployeeMapper mapper;

	@Override
	public EmployeeResponse save(EmployeeRequest request) {
		// TODO Auto-generated method stub

		Employee employee = mapper.toEntity(request);

		Employee saveEmp = repository.save(employee);

		log.info("Data Saved Successfully");

		return mapper.toResponse(saveEmp);
	}

	@Override
	public EmployeeResponse findById(Long id) {
		Employee employee=repository.findEmployeeById(id)
				.orElseThrow(()-> new RuntimeException("Employee not Found"));
		return mapper.toResponse(employee);
	}

	@Override
	public List<EmployeeResponse> findByName(String name) {
		
		return repository.findEmployeeByName(name)
				.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> findByGender(String gender) {
		
		return repository.findEmployeeByGender(gender)
				.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> findBySalary(Double salary) {
		
		return repository.findEmployeeBySalary(salary)
				.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> findByMaxSalary() {
		
		return repository.findByMaxSalary().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponse> findByMinSalary() {
		
		return repository.findByMinSalary()
				.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
	}

}
