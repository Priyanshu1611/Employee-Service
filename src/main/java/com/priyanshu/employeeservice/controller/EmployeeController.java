package com.priyanshu.employeeservice.controller;

import org.springframework.web.bind.annotation.*;

import com.priyanshu.employeeservice.dto.Employee;
import com.priyanshu.employeeservice.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@GetMapping
	public List<Employee> getAll() {
		return service.getAllEmployees();
	}

	@PostMapping
	public Employee add(@RequestBody Employee emp) {
		return service.addEmployee(emp);
	}
}
