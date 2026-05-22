package com.beautysalon.appointment_booking_system.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;

// This class represents a Review given by a user for a service
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                                                // Unique ID for each review (primary key)

    private String comment;                                         // Comment written by the user about the service
    private Integer rating;                                         // Rating given by the user (e.g., 1 to 5)
    private LocalDateTime timestamp = LocalDateTime.now();          // Time when the review was created (auto-set to current time)

    @ManyToOne
    @JoinColumn(name = "service_id")
    @JsonBackReference
    private Service service;                                         // Reference to the service being reviewed
    // Many reviews can belong to one service
    // This links the review to the specific service being reviewed
    // @JsonBackReference helps avoid infinite loops when converting to JSON

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    // Many reviews can be written by one user
    // This links the review to the user who created it

    // required for JPA to create objects
    public Review() {}

    // Getters and Setters
    public Long getId() { return id; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public Service getService() { return service; }
    public void setService(Service service) { this.service = service; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}