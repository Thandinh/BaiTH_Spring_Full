package com.example.baithuchanh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {
    @GetMapping("/calculator")
    public String showForm() {
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(required = false) String a,
            @RequestParam(required = false) String b,
            @RequestParam String op,
            Model model) {

        try {
            double x = Double.parseDouble(a);
            double y = Double.parseDouble(b);
            double result = 0;

            switch (op) {
                case "+" -> result = x + y;
                case "-" -> result = x - y;
                case "*" -> result = x * y;
                case "/" -> {
                    if (y == 0) {
                        model.addAttribute("error", "Không thể chia cho 0");
                        return "calculator";
                    }
                    result = x / y;
                }
            }

            model.addAttribute("result", result);

        } catch (Exception e) {
            model.addAttribute("error", "Vui lòng nhập số hợp lệ");
        }

        return "calculator";
    }
}
