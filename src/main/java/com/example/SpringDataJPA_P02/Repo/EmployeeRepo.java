package com.example.SpringDataJPA_P02.Repo;

import com.example.SpringDataJPA_P02.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer> {
}
