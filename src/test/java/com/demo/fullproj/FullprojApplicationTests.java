package com.demo.fullproj;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.demo.fullproj.entity.Employee;
import com.demo.fullproj.repository.EmployeeRepository;
import com.demo.fullproj.service.EmployeeService;

@SpringBootTest
class FullprojApplicationTests {
	
    @MockBean
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeService employeeService;
    

	@Test
	void addEmployeeTest() {
		Employee employee = new Employee();
        employee.setName("Test");
        employee.setEmail("test@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(50000);
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        Employee saved = employeeService.addEmployee(employee);
        assertNotNull(saved);
        assertEquals("Test", saved.getName());		
	}
	@Test
	void getEmployeeById() {
		Employee employee = new Employee();
		employee.setId(1L);
        employee.setName("Test");
        employee.setEmail("test@gmail.com");
        employee.setDepartment("IT");
        employee.setSalary(50000);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        Employee saved = employeeService.getEnployee(1L);
        assertEquals("Test", saved.getName());		

	}

}
