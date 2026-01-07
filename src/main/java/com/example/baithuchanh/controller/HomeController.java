package com.example.baithuchanh.controller;

import com.example.baithuchanh.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return greetingService.greet();
    }
}
