package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.model.Employee;
import com.beautysalon.appointment_booking_system.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Security Gatekeeper
    private boolean isNotAdmin(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        return (user == null || !"ADMIN".equals(user.getRole()));
    }

    @PostMapping("/add-employee")
    public String addEmployee(@ModelAttribute Employee employee, HttpSession session) {
        if (isNotAdmin(session)) return "redirect:/login";

        employeeService.saveEmployee(employee);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/delete-employee")
    public String deleteEmployee(@RequestParam("id") Long id, HttpSession session) {
        if (isNotAdmin(session)) return "redirect:/login";

        employeeService.deleteEmployee(id);
        return "redirect:/admin/dashboard";
    }
}