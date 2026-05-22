package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.*;
import com.beautysalon.appointment_booking_system.service.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Marks this class as a Spring MVC controller
@Controller

// Base URL for all admin related pages
@RequestMapping("/admin")
public class AdminController {

    // Injecting service classes
    @Autowired private UserService userService;
    @Autowired private AppointmentService appointmentService;
    @Autowired private SalonService salonService;
    @Autowired private EmployeeService employeeService;
    @Autowired private AdminService adminService;

    // Method to check whether the logged user is an admin
    private boolean isNotAdmin(HttpSession session) {

        // Get logged in user from session
        User user = (User) session.getAttribute("loggedInUser");

        // Returns true if user is null or not an ADMIN
        return user == null || !"ADMIN".equals(user.getRole());
    }

    // Opens admin dashboard page
    @GetMapping("/dashboard")
    public String showAdminDashboard(Model model, HttpSession session, HttpServletResponse response) {

        // Redirect to login if not admin
        if (isNotAdmin(session)) return "redirect:/login";

        // Prevent browser caching after logout
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        // Get all appointments from database
        List<Appointment> allAppts = appointmentService.getAllAppointments();

        // Send appointment data to frontend
        model.addAttribute("allAppointments", allAppts);

        // Send services and employees to frontend
        model.addAttribute("allServices", salonService.getAllServices());
        model.addAttribute("allEmployees", employeeService.getAllEmployees());

        // Dashboard statistics
        model.addAttribute("totalBookings", adminService.getTotalBookingCount());
        model.addAttribute("pendingActions", adminService.getPendingActionCount());
        model.addAttribute("revenue", adminService.calculateTotalRevenue());

        // Load admin dashboard page
        return "admin_dashboard";
    }

    // Opens user management page
    @GetMapping("/user-management")
    public String showUserManagement(Model model, HttpSession session, @RequestParam(required = false) String search) {

        // Redirect if not admin
        if (isNotAdmin(session)) return "redirect:/login";

        // Get users with USER role
        model.addAttribute("allUsers", userService.searchCustomersByRole(search, "USER"));

        // Get all admins
        model.addAttribute("allAdmins", userService.searchCustomersByRole("", "ADMIN"));

        // Load page
        return "user_management";
    }

    // Creates a new admin account
    @PostMapping("/create-admin")
    public String createAdmin(@ModelAttribute CustomerAndAdmin admin, HttpSession session) {

        // Security check
        if (isNotAdmin(session)) return "redirect:/login";

        // Save admin to database
        userService.saveAdmin(admin);

        // Redirect with success message
        return "redirect:/admin/user-management?success";
    }

    // Deletes a user account
    @PostMapping("/delete-user")
    public String deleteUser(@RequestParam("id") Long id, HttpSession session) {

        // Security check
        if (isNotAdmin(session)) return "redirect:/login";

        // Delete user using ID
        userService.deleteUser(id);

        // Redirect back to user management page
        return "redirect:/admin/user-management";
    }
}