package com.beautysalon.appointment_booking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee extends User {

    private String phoneNumber;
    private String specialization;
    private int experienceYears;
    private String availability;

    //Default Constructor
    public Employee() {
        super();
    }

    //Parameterized Constructor
    public Employee(String username, String email, String password, String role, String phoneNumber, String specialization, int experienceYears, String availability) {
        super(username, email, password, role);
        this.phoneNumber = phoneNumber;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.availability = availability;
    }

    // Getters and Setters
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
}