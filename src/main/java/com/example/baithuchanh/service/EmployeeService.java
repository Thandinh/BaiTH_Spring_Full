package com.example.baithuchanh.service;

import com.example.baithuchanh.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> findAll();

    Employee save(Employee employee);

    Employee findById(Long id);

    void deleteById(Long id);
}
