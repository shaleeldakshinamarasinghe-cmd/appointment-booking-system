package com.beautysalon.appointment_booking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class CustomerAndAdmin extends User {

    //Default Constructor
    public CustomerAndAdmin() {
        super();
    }

    //Parameterized Constructor
    public CustomerAndAdmin(String username, String email, String password, String role) {

        super(username, email, password, role);

    }
}