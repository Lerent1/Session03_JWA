package org.example.ss03.controller;

import org.example.ss03.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {
    @GetMapping("/employees")
    public String showEmployee(Model model) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Tran Van B", "Dev", 20000));
        list.add(new Employee(2, "Nguyen Van A", "Training", 10000));
        list.add(new Employee(3, "Lo Thi C", "Training", 10000));
        model.addAttribute("employees", list);
        return "employee-list";
    }
}
