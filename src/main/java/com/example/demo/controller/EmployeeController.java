package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/employees")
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
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);

    }

    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public Employee creatEmployee(@RequestBody Employee employee){
        return employeeService.creatEmployee(employee);
    }
    //multiple pararameter
    @GetMapping("filter")
    public String FilterEmployee(@RequestParam String name, @RequestParam String department){
        return "employee details= "+"name:"+name+"department:"+department;
    }

    @PutMapping("/{id}")
    public Employee updatEmployee(@PathVariable int id, @RequestBody Employee employee){
        return employeeService.updatEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable int id){
        employeeService.deletEmployee(id);
    }
}
