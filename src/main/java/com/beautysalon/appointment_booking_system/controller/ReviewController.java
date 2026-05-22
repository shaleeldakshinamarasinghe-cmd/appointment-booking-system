package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.Service;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.service.ReviewService;
import com.beautysalon.appointment_booking_system.service.SalonService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller                                                                     // Marks this class as a Spring MVC controller
@RequestMapping("/reviews")                                                     // Base URL path for all review-related actions
public class ReviewController {

    @Autowired
    private ReviewService reviewService;                                        // Handles review-related business logic

    @Autowired
    private SalonService salonService;                                          // Handles salon service-related operations

    // Handles adding a new review for a service
    @PostMapping("/services/{id}/add-review")
    public String addReview(@PathVariable Long id,                              // Gets service ID from URL
                            @RequestParam String comment,                       // Gets review comment from form input
                            @RequestParam int rating,                           // Gets rating value from form input
                            HttpSession session) {

        // Get the currently logged-in user from session
        User user = (User) session.getAttribute("loggedInUser");

        // If user is not logged in, redirect to login page
        if (user == null) return "redirect:/login";

        // Save the review using ReviewService
        reviewService.addReview(id, comment, rating, user);

        // Find the service using its ID
        Optional<Service> serviceOpt = salonService.getServiceById(id);

        if (serviceOpt.isPresent()) {

            // Get the service object from Optional
            Service foundService = serviceOpt.get();

            // Get the service name
            String serviceName = foundService.getName();

            // Redirect back to booking page with selected service
            return "redirect:/book?service=" + serviceName;

        } else {
            // If service is not found, redirect to services page
            return "redirect:/services";
        }
    }

    // Handles deleting a review
    @PostMapping("/review/delete/{id}")
    public String deleteReview(@PathVariable Long id,               // Gets review ID from URL
                               HttpSession session,
                               @RequestParam(required = false) String serviceName) {

        // Get the currently logged-in user from session
        User loggedInUser = (User) session.getAttribute("loggedInUser");

        // If user is not logged in, redirect to login page
        if (loggedInUser == null) return "redirect:/login";

        // Delete the review only if it belongs to the logged-in user
        reviewService.deleteReviewIfOwnedByUser(id, loggedInUser);

        // Redirect back to booking page if service name exists
        if (serviceName != null && !serviceName.isEmpty()) {
            return "redirect:/book?service=" + serviceName;
        }

        // Otherwise redirect to services page
        return "redirect:/services";
    }
}