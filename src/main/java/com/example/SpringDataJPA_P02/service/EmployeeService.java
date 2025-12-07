package com.example.SpringDataJPA_P02.service;


import com.example.SpringDataJPA_P02.Repo.EmployeeRepo;
import com.example.SpringDataJPA_P02.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    public Employee saveEmployee(Employee employee){
       return employeeRepo.save(employee);
    }

    public List<Employee> getAllEmployee(){
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(int id){
        return employeeRepo.findById(id).orElse(null);
    }
    public Employee updateEmployee(int id,Employee employee){
        Employee emp=employeeRepo.findById(id).orElse(null);

        if(emp!=null){
            emp.setAge(employee.getAge());
            emp.setDesignation(employee.getDesignation());
            emp.setName(employee.getName());
            emp.setEmail(employee.getEmail());
            return employeeRepo.save(emp);
        }
        return null;
    }

    public Employee updateAgeAndEmail(int id,Employee employee){
        Employee employee1 = employeeRepo.findById(id).orElse(null);

        if(employee1==null){
            return null;
        }

        employee1.setEmail(employee.getEmail());
        employee1.setAge(employee.getAge());

        return employeeRepo.save(employee1);

    }

    public Employee deleteEmployee(int id){
        Employee employee=employeeRepo.findById(id).orElse(null);
        if(employee==null){
            return null;
        }
        employeeRepo.deleteById(id);

        return employee;
    }

}
