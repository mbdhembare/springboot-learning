package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmpoyeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;


    public EmpoyeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
   
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(int Id) {
        return employeeRepository.findById(Id).orElseThrow(()->new EmployeeNotFoundException("Employee Not Found with id"+ Id));
    }

    @Override
    public Employee creatEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updatEmployee(int id, Employee employee){
        Employee existingEmployee=employeeRepository.findById(id).orElse(null);
        if (existingEmployee==null){
            throw new EmployeeNotFoundException("Employee not Found");
        }
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmployee);
        
    }

    @Override
    public void deletEmployee(int id) {
         employeeRepository.deleteById(id);
    }

}
