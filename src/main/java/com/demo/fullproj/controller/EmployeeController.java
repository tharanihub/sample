package com.demo.fullproj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.fullproj.entity.Employee;
import com.demo.fullproj.service.EmployeeService;
@RequestMapping("/employee")
@RestController
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	@PostMapping("/addEmployee")
	public ResponseEntity<String> addEmployee(@RequestBody Employee employee){
		employeeService.addEmployee(employee);
	    System.out.println("Controller hit");

		return ResponseEntity.ok("added successfully");
		}
	@GetMapping("/getEmployeeById/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable Long id){
		return ResponseEntity.ok(employeeService.getEnployee(id));
				
		}
}
