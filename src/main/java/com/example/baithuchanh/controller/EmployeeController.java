package com.example.baithuchanh.controller;

import com.example.baithuchanh.model.Employee;
import com.example.baithuchanh.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    // 1. Hiển thị danh sách nhân viên (Bài 4 & Bài 6)
    @GetMapping("/list")
    public String listEmployees(Model model) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Nguyen Van A", 1200)); // Sẽ tô đỏ và loại Giỏi
        list.add(new Employee("Tran Thi B", 800));    // Loại Khá
        list.add(new Employee("Le Van C", 1500));    // Sẽ tô đỏ và loại Giỏi

        model.addAttribute("employees", list);
        return "list-employees"; // Trả về list-employees.html
    }

    // 2. Hiển thị form thêm nhân viên (Bài 5 & Bài 6)
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // Tạo Map phòng ban để đổ vào Select Box
        Map<String, String> departments = new HashMap<>();
        departments.put("CNTT", "Công nghệ thông tin");
        departments.put("NS", "Nhân sự");
        departments.put("KD", "Kinh doanh");

        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departments);
        return "add-employee"; // Trả về add-employee.html
    }

    // 3. Xử lý sau khi submit form (Kết quả)
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee emp, Model model) {
        // Sau khi nhận dữ liệu từ form, truyền đối tượng sang trang kết quả
        model.addAttribute("emp", emp);
        return "result"; // Trả về result.html
    }
}