package com.spring.mvc;

import java.util.HashMap;
import java.util.Map;

import com.spring.mvc.validation.CheckEmail;
import jakarta.validation.constraints.*;

public class Employee {
    @NotEmpty(message = "required")
    private String name;
    @Size(min = 6,message = "min length 6 symbols")
    private String surname;
    @Pattern(regexp = "\\d{3}-\\d{2}-\\d{2}", message = "please use pattern XXX-XX-XX")
    private String phoneNumber;
    @Max(value = 1000, message = "must be less than 1001")
    @Min(value = 100, message = "must be greater than 499")
    private int salary;
    @CheckEmail(value = "abc.com", message = "email must end with abc.com")
    private String email;
    private String carBrand;
    private Map<String,String> departments;
    private Map<String,String> carBrands;
    private String[] languages;
    private String department;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
