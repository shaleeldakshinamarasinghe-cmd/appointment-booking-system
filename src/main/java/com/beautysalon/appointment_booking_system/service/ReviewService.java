package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.Review;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.repository.ReviewRepository;
import com.beautysalon.appointment_booking_system.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

// Marks this class as a Service layer component in Spring Boot
@Service
public class ReviewService {

    // Injects ReviewRepository to perform review database operations
    @Autowired
    private ReviewRepository reviewRepository;

    // Method to add a new review for a service
    @Autowired
    private ServiceRepository serviceRepository;

    public void addReview(Long serviceId, String comment, int rating, User user) {

        // Find the service using the given service ID
        java.util.Optional<com.beautysalon.appointment_booking_system.model.Service> serviceOpt =
                serviceRepository.findById(serviceId);

        if (serviceOpt.isPresent()) {

            // Get the service object from Optional
            com.beautysalon.appointment_booking_system.model.Service targetService = serviceOpt.get();

            Review review = new Review();

            // Set the related service for the review
            review.setService(targetService);

            // Set the user who created the review
            review.setUser(user);

            // Set the review comment
            review.setComment(comment);

            // Set the review rating
            review.setRating(rating);

            reviewRepository.save(review);
        }
    }

    public boolean deleteReviewIfOwnedByUser(Long reviewId, User loggedInUser) {
        Optional<Review> reviewOpt = reviewRepository.findById(reviewId);

        if (reviewOpt.isPresent()) {

            // Get the review object from Optional
            Review review = reviewOpt.get();

            // Check whether the review belongs to the logged-in user
            if (review.getUser() != null && review.getUser().getUserID().equals(loggedInUser.getUserID())) {
                reviewRepository.delete(review);

                // Return true if deletion is successful
                return true;
            }
        }

        // Return false if review is not found or user is not the owner
        return false;
    }
}