package com.beautysalon.appointment_booking_system.repository;

import com.beautysalon.appointment_booking_system.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repository interface for Review database operations
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Gets all reviews related to a specific service ID
    List<Review> findByServiceId(Long serviceId);
}