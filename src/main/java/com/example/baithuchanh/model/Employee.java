package com.example.baithuchanh.model;

import java.util.List;

public class Employee {
    private String name;
    private String gender;
    private String department;
    private List<String> skills;
    private double salary;

    // Constructors
    public Employee() {}
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getters và Setters (Bắt buộc phải có để Thymeleaf đọc được dữ liệu)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}