package com.example.SpringDataJPA_P02.controller;

import com.example.SpringDataJPA_P02.entity.Employee;
import com.example.SpringDataJPA_P02.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/save")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        Employee employee1=employeeService.saveEmployee(employee);

        return ResponseEntity.status(HttpStatus.CREATED).body(employee1);
    }

    @GetMapping("/allEmployee")
    public ResponseEntity<List<Employee>> getAllEmployee(){
        List<Employee>employeeList=employeeService.getAllEmployee();

        return ResponseEntity.ok(employeeList);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id){
        Employee employee=employeeService.getEmployeeById(id);
        if(employee==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(employee);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void>updateEmployeeById(@PathVariable int id, @RequestBody Employee employee){

        Employee employee1=employeeService.updateEmployee(id,employee);

        if(employee1==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void>updateAgeAndEmail(@PathVariable int id, @RequestBody Employee employee){
        Employee employee1 =employeeService.updateAgeAndEmail(id,employee);

        if(employee1==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteEmployee(@PathVariable int id){
        Employee emp=employeeService.deleteEmployee(id);

        if(emp==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
