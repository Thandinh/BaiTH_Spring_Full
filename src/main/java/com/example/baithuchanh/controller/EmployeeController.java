package com.example.baithuchanh.controller;

import com.example.baithuchanh.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    // Hiển thị 1 nhân viên
    @GetMapping("/employee")
    public String employee(Model model) {
        Employee emp = new Employee(1L, "Nguyễn Văn A", 12000000.0);
        model.addAttribute("employee", emp);
        return "employee";
    }

    // Thử thách: danh sách 5 nhân viên
    @GetMapping("/employees")
    public String employees(Model model) {
        List<Employee> list = List.of(
                new Employee(1L, "Nguyễn Văn A", 12000000.0),
                new Employee(2L, "Trần Thị B", 15000000.0),
                new Employee(3L, "Lê Văn C", 10000000.0),
                new Employee(4L, "Phạm Thị D", 18000000.0),
                new Employee(5L, "Hoàng Văn E", 22000000.0)
        );
        model.addAttribute("employees", list);
        return "employee-list";
    }
}