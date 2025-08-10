package com.spring.mvc;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

//import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/employee")
public class MyController {
    @RequestMapping("/askDetails")
    public String askEmployeeDetails(Model model) {
        Employee emp = new Employee();
        emp.setName("Vlad");
        emp.setSurname("Smirnov");
        emp.setSalary(500);
        model.addAttribute("employee", emp);
        return "ask-emp-details-view";
    }


//    @RequestMapping("/showDetails")
//    public String showEmployeeDetails(HttpServletRequest request, Model model) {
//
//        String param = request.getParameter("employeeName");
//        model.addAttribute("nameAttribute","Mr." + param);
//        return "show-emp-details-view";
//    }

//    @RequestMapping("/showDetails")
//    public String showEmployeeDetails(@RequestParam("employeeName") String empName , Model model) {
//        model.addAttribute("nameAttribute","Mr." + empName);
//        return "show-emp-details-view";
//    }

    @RequestMapping("/showDetails")
    public String showEmployeeDetails(@ModelAttribute("employee") Employee emp ) {

        emp.setSurname("Mr " + emp.getSurname());
        emp.setName(emp.getName() + '!');
        emp.setSalary(emp.getSalary() * 10);

        return "show-emp-details-view";
    }

}
