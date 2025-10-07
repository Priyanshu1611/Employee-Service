package com.priyanshu.employeeservice.service;




import org.springframework.stereotype.Service;

import com.priyanshu.employeeservice.dto.Employee;

import java.util.*;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1, "Priyanshu", "IT"));
        employees.add(new Employee(2, "Vaibhav", "Finance"));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee addEmployee(Employee emp) {
        employees.add(emp);
        return emp;
    }
}

