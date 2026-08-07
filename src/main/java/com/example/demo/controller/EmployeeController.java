package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public String getEmployees(){
        return "List of Employees";
    }

    @GetMapping("/employeeJson")
    public Map<String, Object> getemployeeJson(){

        Map<String, Object> emp=new HashMap<>();
        emp.put("id", 1);
        emp.put("name", "Monali");
        emp.put("department", "Engneering");

        return emp;
    }
}
