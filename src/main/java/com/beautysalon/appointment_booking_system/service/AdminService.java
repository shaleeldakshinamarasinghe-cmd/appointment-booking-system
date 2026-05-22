package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.Appointment;
import com.beautysalon.appointment_booking_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service    // Marks this class as a service layer component
public class AdminService {

    @Autowired  // Injects AppointmentRepository automatically
    private AppointmentRepository appointmentRepository;

    // Method to calculate total revenue from all appointments
    public String calculateTotalRevenue() {

        // Get all appointments from database
        List<Appointment> allAppts = appointmentRepository.findAll();
        double total = 0.0;

        // Loop through each appointment
        for (Appointment appt : allAppts) {

            // Check whether the appointment has a service
            if (appt.getService() != null) {

                // Add service price to total revenue
                total += appt.getService().getPrice();
            } else {

                // Temporary fallback value if service is missing
                total += 2500.0;
            }
        }

        // Return formatted revenue amount
        return "LKR " + String.format("%.2f", total);
    }

    // Method to count appointments with PENDING status
    public long getPendingActionCount() {
        return appointmentRepository.findAll().stream()
                .filter(a -> "PENDING".equalsIgnoreCase(a.getStatus()))
                .count();
    }

    // Method to get total number of bookings
    public long getTotalBookingCount() {
        return appointmentRepository.count();
    }
}