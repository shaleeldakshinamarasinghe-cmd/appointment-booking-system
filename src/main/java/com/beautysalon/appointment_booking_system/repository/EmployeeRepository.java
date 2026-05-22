package com.beautysalon.appointment_booking_system.repository;

import com.beautysalon.appointment_booking_system.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByUsername(String username);

}