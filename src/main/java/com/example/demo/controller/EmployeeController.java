package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //@RequestParam
    @GetMapping("/search")
    public String searchEmployee(@RequestParam String name){
        return "name of employee= " + name;
    }

    //@PathVariable
    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);

    }

    @GetMapping("/getallemployees")
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployees();
    }

    //multiple pararameter
    @GetMapping("filter")
    public String FilterEmployee(@RequestParam String name, @RequestParam String department){
        return "employee details= "+"name:"+name+"department:"+department;
    }
}
