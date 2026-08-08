package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class EmployeeController {

    //@RequestParam
    @GetMapping("/search")
    public String searchEmployee(@RequestParam String name){
        return "name of employee= " + name;
    }

    //@PathVariable
    @GetMapping("/employee/{id}")
    public String getEmployeeById(@PathVariable int id){
        return "employee Id= " + id;

    }

    //Json Object
    @GetMapping("/employee")
    public Map<String, Object> getEmployee() {
        Map<String, Object> employee = new HashMap<>();
        employee.put("id", 1);
        employee.put("name", "Monali");
        employee.put("department", "Engineering");

        return employee;
    }

    //multiple pararameter
    @GetMapping("filter")
    public String FilterEmployee(@RequestParam String name, @RequestParam String department){
        return "employee details= "+"name:"+name+"department:"+department;
    }
}
