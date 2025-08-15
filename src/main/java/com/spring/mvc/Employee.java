package com.spring.mvc;

import java.util.HashMap;
import java.util.Map;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Employee {
    @NotEmpty(message = "required")
    private String name;
    @Size(min = 6,message = "min length 6 symbols")
    private String surname;
    private String carBrand;
    private Map<String,String> departments;
    private Map<String,String> carBrands;
    private String[] languages;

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

        this.carBrands = new HashMap<>();
        this.carBrands.put("BMW","BMW");
        this.carBrands.put("Audi","Audi");
        this.carBrands.put("VAZ","VAZ");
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

    public String getCarBrand() {
        return carBrand;
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
    }

    public Map<String, String> getCarBrands() {
        return carBrands;
    }

    public void setCarBrands(Map<String, String> carBrands) {
        this.carBrands = carBrands;
    }

    public String[] getLanguages() {
        return languages;
    }

    public void setLanguages(String[] languages) {
        this.languages = languages;
    }
}
