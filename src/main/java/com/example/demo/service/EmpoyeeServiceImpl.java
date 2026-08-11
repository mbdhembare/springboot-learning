package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;

@Service
public class EmpoyeeServiceImpl implements EmployeeService{

    private List<Employee> employees= new ArrayList<>();
    


    public EmpoyeeServiceImpl() {
        employees.add(new Employee(
            1,
            "monali",
            "mona@gmail.com",
            "cse",
            3000)
        );
        employees.add(new Employee(
            2,
            "sagar",
            "sagar@gmail.com",
            "mech",
            8000)
        );
        employees.add(new Employee(
            3,
            "puja",
            "puja@gmail.com",
            "civil",
            7000)
        );
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @Override
    public Employee getEmployeeById(int Id) {
        for (Employee employee : employees) {
            if (employee.getId()==Id) {
                return employee;
                
            }
        }

        return null;
    }

}
