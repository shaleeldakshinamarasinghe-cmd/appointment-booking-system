package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.Service;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.service.SalonService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ServiceController {

    @Autowired
    private SalonService salonService;

    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        return user != null && "ADMIN".equals(user.getRole());
    }

    @GetMapping("/services")
    public String showServicesPage(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) { return "redirect:/login"; }

        model.addAttribute("allServices", salonService.getAllServices());
        return "services";
    }

    @PostMapping("/add-service")
    public String addService(@ModelAttribute Service service, HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        salonService.saveService(service);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/delete-service")
    public String deleteService(@RequestParam("id") Long id, HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        salonService.deleteService(id);
        return "redirect:/admin/dashboard";
    }
}