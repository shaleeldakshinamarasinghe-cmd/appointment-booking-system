package com.beautysalon.appointment_booking_system.repository;

import com.beautysalon.appointment_booking_system.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    List<Service> findByCategory(String category);
    Optional<Service> findByName(String name);

}