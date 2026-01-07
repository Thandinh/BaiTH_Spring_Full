package com.example.baithuchanh.controller;

import com.example.baithuchanh.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping("/add")
    public String showForm(Model model) {

        model.addAttribute("employee", new Employee());

        Map<String, String> departments = new LinkedHashMap<>();
        departments.put("CNTT", "Công nghệ thông tin");
        departments.put("NS", "Nhân sự");
        departments.put("KD", "Kinh doanh");

        model.addAttribute("departments", departments);

        return "add-employee";
    }

    @PostMapping("/result")
    public String submitForm(@ModelAttribute Employee employee, Model model) {
        model.addAttribute("employee", employee);
        return "result";
    }
}