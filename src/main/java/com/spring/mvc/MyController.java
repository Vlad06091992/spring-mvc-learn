package com.spring.mvc;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

//import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController {
    @RequestMapping("/")
    public String showFirstView() {
        return "first-view";
    }

    @RequestMapping("/askDetails")
    public String askEmployeeDetails() {
        return "ask-emp-details-view";
    }


    @RequestMapping("/showDetails")
    public String showEmployeeDetails(HttpServletRequest request, Model model) {

        String param = request.getParameter("employeeName");
        model.addAttribute("nameAttribute","Mr." + param);
        return "show-emp-details-view";
    }
}
