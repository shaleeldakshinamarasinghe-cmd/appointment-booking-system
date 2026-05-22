package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.CustomerAndAdmin;
import com.beautysalon.appointment_booking_system.model.User;
import com.beautysalon.appointment_booking_system.repository.CustomerAndAdminRepository;
import org.springframework.beans.factory.annotation.Autowired;                                  //Imports autowired annotation
import org.springframework.stereotype.Service;                                                  //Imports Service annotation

import java.util.List;                                                                          //Imports List class
import java.util.Optional;                                                                      //Imports Optional class

@Service
public class UserService {

    @Autowired private CustomerAndAdminRepository customerAndAdminRepository;                   //Injects repository bean

    //Method used to create a customer object and register new customer
    public void registerCustomer(String username, String email, String password) {

        //Checks if email has been entered
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email is required for registration!");
        }

        //Checks if username has already been taken
        if (customerAndAdminRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username is already taken!");
        }

        //Creates new customer object
        CustomerAndAdmin newCust = new CustomerAndAdmin();

        //Uses setter methods to set values to attributes
        newCust.setUsername(username);
        newCust.setEmail(email);
        newCust.setPassword(password);
        newCust.setRole("USER");

        //Uses repository to save customer object to database
        customerAndAdminRepository.save(newCust);
    }

    //Method to check if username and password is correct
    public User authenticate(String username, String password) {

        //Uses repository to search for user using username
        Optional<CustomerAndAdmin> optionalUser = customerAndAdminRepository.findByUsername(username);

        //Checks if user is present in database
        if (optionalUser.isPresent()) {
            CustomerAndAdmin user = optionalUser.get();

            //Checks if password in database matches the entered password
            if (user.getPassword().equals(password)) {
                return user;
            }
        }

        //If user is not present returns null
        return null;
    }

    //Used to search for users using username and filter using role
    public List<CustomerAndAdmin> searchCustomersByRole(String search, String role) {

        //If search is empty, returns the list of all customer accounts
        if (search == null || search.isEmpty()) {
            return customerAndAdminRepository.findByRole(role);
        }

        //Else searches the database for the username and returns the customer account
        return customerAndAdminRepository.findByUsernameContainingAndRole(search, role);
    }


    //Saves admin to database (Sets customer object role to ADMIN and saves to user table)
    public void saveAdmin(CustomerAndAdmin admin) {
        admin.setRole("ADMIN");
        customerAndAdminRepository.save(admin);
    }

    //Method used to delete user using user ID
    public void deleteUser(Long id) {
        customerAndAdminRepository.deleteById(id);
    }
}
