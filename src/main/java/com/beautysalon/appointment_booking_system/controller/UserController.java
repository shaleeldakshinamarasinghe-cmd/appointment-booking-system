package com.beautysalon.appointment_booking_system.controller;

import com.beautysalon.appointment_booking_system.model.User;                //imports user class file
import com.beautysalon.appointment_booking_system.service.UserService;       //imports UserService class
import jakarta.servlet.http.HttpSession;                                     //imports jakarta session management object
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;                                          //imports model object
import org.springframework.web.bind.annotation.*;                             //imports all spring web annotations


@Controller
public class UserController {

    @Autowired private UserService userService;                                  //Inserts reference to Bean


    //USER AUTHENTICATION AND LOGIN APIs

    //Used to display login page to user
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    //Terminates current session and returns user to login page
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    //Handles user login and user registration
    @PostMapping("/user")
    public String handleUserAction(@RequestParam String action,
                                   @RequestParam String username,
                                   @RequestParam(required = false) String email,
                                   @RequestParam String password,
                                   HttpSession session,
                                   Model model) {

        try {

            //Checks if user is on the register tab
            if ("register".equals(action)) {
                userService.registerCustomer(username, email, password);
                model.addAttribute("message", "Account created! Please sign in.");      //Model object used to send data to frontend
            }

            //Checks if user is on the login tab
            else if ("login".equals(action)) {

                User user = userService.authenticate(username, password);

                if (user != null) {
                    //Session object is set to a "loggedInUser" session and is now tied to the user object
                    session.setAttribute("loggedInUser", user);
                    return "ADMIN".equals(user.getRole()) ? "redirect:/admin/dashboard" : "redirect:/services";
                }

                model.addAttribute("error", "Invalid username or password.");

            }

        }

        //Catches any exception objects thrown by registerCustomer
        catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
        }

        return "login";
    }



    //CUSTOMER ACCOUNT MANAGEMENT FROM DASHBOARD APIs

    //Display all customer accounts and searched accounts on customer management tab
    @GetMapping("/management")
    public String showCustomerManagement(Model model,
                                         HttpSession session,
                                         @RequestParam(required = false) String search) {

        //Ensures only admin accounts can access Customer management tab
        if (!isAdmin(session)) { return "redirect:/login"; }

        model.addAttribute("allUsers", userService.searchCustomersByRole(search, "USER"));

        return "user_management";
    }

    //Used to delete a customer account
    @PostMapping("/delete")
    public String deleteCustomer(@RequestParam Long id, HttpSession session) {

        //Ensures only admins can delete customer accounts
        if (!isAdmin(session)) { return "redirect:/login"; }

        userService.deleteUser(id);
        return "redirect:/user/management";
    }

    //Used to check if current logged-in user is an Admin
    private boolean isAdmin(HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        return (user != null && "ADMIN".equals(user.getRole()));

    }
}