package com.spring.mvc;

import java.util.HashMap;
import java.util.Map;

public class Employee {
    private String surname;
    private String name;
    private Map<String,String> departments;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    private String department;
    private int salary;

    public Employee() {
        this.departments = new HashMap<>();
        this.departments.put("IT","Information Technology");
        this.departments.put("HR","Human Resources");
        this.departments.put("Sales","Sales");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }



    public Map<String,String> getDepartments() {
        return departments;
    }

    public void setDepartments(Map<String, String> departments) {
        this.departments = departments;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
