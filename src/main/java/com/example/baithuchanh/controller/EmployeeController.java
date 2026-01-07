package com.example.baithuchanh.controller;

import com.example.baithuchanh.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String listEmployees(Model model) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Nguyễn Văn A", 900));
        employees.add(new Employee(2, "Trần Thị B", 1500));
        employees.add(new Employee(3, "Lê Văn C", 1200));
        employees.add(new Employee(4, "Phạm Thị D", 800));

        model.addAttribute("employees", employees);

        return "list-employees";
    }
}