package com.beautysalon.appointment_booking_system.repository;

import com.beautysalon.appointment_booking_system.model.Appointment;
import com.beautysalon.appointment_booking_system.model.User; // Import the User model
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByUser(User user);

}