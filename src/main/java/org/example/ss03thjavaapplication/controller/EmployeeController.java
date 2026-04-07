package org.example.ss03thjavaapplication.controller;

import org.example.ss03thjavaapplication.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping
public class EmployeeController {
    @RequestMapping(value = "/employee", method = RequestMethod.GET)
    public String getEmployees(Model model) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Nguyen A", "IT", 50000));
        employees.add(new Employee(2, "Van B", "HR", 45000));
        employees.add(new Employee(3, "Le C", "Finance", 60000));

        model.addAttribute("employees", employees);

        return "employee-list";
    }
}
