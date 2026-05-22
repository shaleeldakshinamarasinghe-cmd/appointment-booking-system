package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.Appointment;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private SalonService salonService;

    public Appointment createAppointment(Appointment appointment, User user) {
        appointment.setUser(user);
        appointment.setStatus("PENDING");

        Optional<com.beautysalon.appointment_booking_system.model.Service> serviceOpt = salonService.getServiceByName(appointment.getServiceName());
        serviceOpt.ifPresent(appointment::setService);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsForUser(User user) {
        return appointmentRepository.findByUser(user);
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public void updateStatus(Long id, String status) {

        java.util.Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);

        if (appointmentOptional.isPresent()) {
            Appointment appt = appointmentOptional.get();
            appt.setStatus(status);
            appointmentRepository.save(appt);
        }
        else {
            throw new IllegalArgumentException("Invalid appointment Id: " + id);
        }
    }

    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

}