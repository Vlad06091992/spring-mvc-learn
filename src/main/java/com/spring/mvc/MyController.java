package com.spring.mvc;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

//import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/employee")
public class MyController {
    @RequestMapping("/askDetails")
    public String askEmployeeDetails(Model model) {
        Employee emp = new Employee();
//        emp.setName("Vlad");
//        emp.setSurname("Smirnov");
//        emp.setSalary(500);
        model.addAttribute("employee", emp);
        return "ask-emp-details-view";
    }

    @RequestMapping("/showDetails")
    public String showEmployeeDetails(@Valid @ModelAttribute("employee") Employee emp, BindingResult bindingResult) {


        boolean b = bindingResult.hasErrors();
        if(b){
            return "ask-emp-details-view";
        } else {
            emp.setSurname("Mr " + emp.getSurname());
            emp.setName(emp.getName() + '!');
            emp.setSalary(emp.getSalary() * 10);

            return "show-emp-details-view";
        }


    }

}
