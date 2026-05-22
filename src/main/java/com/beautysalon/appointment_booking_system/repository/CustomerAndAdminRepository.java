package com.beautysalon.appointment_booking_system.repository;

import com.beautysalon.appointment_booking_system.model.CustomerAndAdmin;   //Imports main entity which database interacts with
import org.springframework.data.jpa.repository.JpaRepository;               //Allows built-in database operations
import java.util.List;                                                      //Imports list object to hold CustomerAndAdmin objects
import java.util.Optional;                                                  //Imports Optional object (used to prevent crashes)

public interface CustomerAndAdminRepository extends JpaRepository<CustomerAndAdmin, Long> {

    //Used to search database for username when logging in (Username may not exist)
    Optional<CustomerAndAdmin> findByUsername(String username);

    //Used to search database for certain types of users (admins or customers)
    List<CustomerAndAdmin> findByRole(String role);

    //Used to search for users based on their role (USED IN SEARCH BAR)
    List<CustomerAndAdmin> findByUsernameContainingAndRole(String username, String role);

}

