package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.Appointment;
import com.beautysalon.appointment_booking_system.model.Service;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.service.AppointmentService;
import com.beautysalon.appointment_booking_system.service.SalonService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private SalonService salonService;

    // Security Check
    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        return (user != null && "ADMIN".equals(user.getRole()));
    }

    @GetMapping("/book")
    public String showBookingPage(@RequestParam String service, Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) { return "redirect:/login"; }

        model.addAttribute("selectedService", service);
        model.addAttribute("currentUsername", user.getUsername());

        Optional<Service> optionalService = salonService.getServiceByName(service);

        if (optionalService.isPresent()) {
            Service s = optionalService.get();
            model.addAttribute("service", s);
        }


        return "bookappointment";
    }

    @PostMapping("/confirm-booking")
    public String confirmBooking(@ModelAttribute Appointment appointment, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) { return "redirect:/login"; }

        Appointment savedAppt = appointmentService.createAppointment(appointment, user);

        String redirectUrl = "redirect:/success?id=" + savedAppt.getId();

        return redirectUrl;
    }

    @GetMapping("/myappointments")
    public String showMyAppointments(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) { return "redirect:/login"; }

        List<Appointment> userAppointments = appointmentService.getAppointmentsForUser(user);
        model.addAttribute("allAppointments", userAppointments);

        return "myappointments";

    }

    @GetMapping("/success")
    public String showSuccessPage(@RequestParam Long id, Model model, HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) { return "redirect:/login"; }

        Optional<Appointment> optionalAppt = appointmentService.getAppointmentById(id);

        if (optionalAppt.isPresent()) {
            Appointment appt = optionalAppt.get();
            model.addAttribute("appt", appt);
        }

        return "confirmation";

    }

    //APPOINTMENT MANAGEMENT APIs

    @PostMapping("/admin/confirm-appointment")
    public String confirmAppointment(@RequestParam("id") Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        appointmentService.updateStatus(id, "CONFIRMED");
        return "redirect:/admin/dashboard?confirmed";
    }

    @PostMapping("/admin/cancel-appointment")
    public String cancelAppointment(@RequestParam Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        appointmentService.updateStatus(id, "CANCELLED");
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/delete-appointment")
    public String deleteAppointment(@RequestParam("id") Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/login";

        appointmentService.deleteAppointment(id);
        return "redirect:/admin/dashboard";
    }
}