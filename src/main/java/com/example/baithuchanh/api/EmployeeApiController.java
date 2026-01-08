package com.example.baithuchanh.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.baithuchanh.entity.Employee;
import com.example.baithuchanh.service.EmployeeService;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeApiController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * GET /api/v1/employees
     * Trả về danh sách nhân viên (JSON)
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    /**
     * GET /api/v1/employees/{id}
     * Trả về chi tiết 1 nhân viên
     */
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.findById(id);
    }
}
