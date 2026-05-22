package com.beautysalon.appointment_booking_system.model;

import jakarta.persistence.*;   //Jakarta Persistence API imported to get annotations
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity                                                  //database object
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS) //Creates a separate independent table for each concrete subclass (Employee and CustomerAndAdmin)
public abstract class User {                             //Abstract class

    @Id                                                  //userID is set as the primary key in the database
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "userID")                             //attribute userID mapped to a specific column in the database
    private Long userID;

    @Email(message = "Please provide a valid email address")                        //Ensures correct email format is used
    @NotBlank                                                                       //Prevents blank spaces in the email address
    private String email;

    //Private attributes (used for ENCAPSULATION)
    private String username;
    private String password;
    private String role;

    //Default Constructor for User (Hibernate REQUIRES a default no argguments constructor)
    public User() {}

    //Parameterized Constructor for User (Used for constructor chaining by subclasses)
    public User(String username, String email, String password, String role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters and Setters
    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}