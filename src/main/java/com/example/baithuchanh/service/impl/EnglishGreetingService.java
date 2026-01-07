package com.example.baithuchanh.service.impl;

import com.example.baithuchanh.service.GreetingService;
import org.springframework.stereotype.Component;

@Component
public class EnglishGreetingService implements GreetingService {

    @Override
    public String greet() {
        return "Hello Spring MVC";
    }
}
