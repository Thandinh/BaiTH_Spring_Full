package com.example.baithuchanh.controller;

import com.example.baithuchanh.model.Employee;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {

    @GetMapping("/employee/form")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/employee/save")
    public String saveEmployee(
            @Valid Employee employee,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "employee-form";
        }

        model.addAttribute("employee", employee);
        return "employee-success";
    }
}