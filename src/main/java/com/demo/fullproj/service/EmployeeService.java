package com.demo.fullproj.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.fullproj.entity.Employee;
import com.demo.fullproj.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired	
	EmployeeRepository employeeRepository;
	
	private final static Logger log= LoggerFactory.getLogger(EmployeeService.class);
	
	
	public Employee addEmployee(Employee employee) {
		Employee result= employeeRepository.save(employee);	
		return result;
	}
	public Employee getEnployee(Long id) {
		return employeeRepository.findById(id).orElseThrow( () -> new RuntimeException("Employee not found"));
	}
}
