package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int Id);
    Employee creatEmployee(Employee employee);
    Employee updatEmployee(int id, Employee employee);
    void deletEmployee(int id);
}
