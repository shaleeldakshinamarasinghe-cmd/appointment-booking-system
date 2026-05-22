package com.beautysalon.appointment_booking_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;
    private String serviceName;
    private String appointmentDate;
    private String appointmentTime;
    private String status = "PENDING"; //Default Status is PENDING

    // Inside Appointment.java
    @ManyToOne
    @JoinColumn(name = "service_id") // This creates the 'service_id' column in the DB
    private Service service;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")
    private User user;

    //Getters
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getServiceName() { return serviceName; }
    public String getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getStatus() { return status; }

    //Getter for the linked Service
    public Service getService() { return service; }

    //Getter for the linked User
    public User getUser() { return user; }

    //Setter methods
    public void setId(Long id) { this.id = id; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }
    public void setStatus(String status) { this.status = status; }

    //Setter for the linked service
    public void setService(Service service) { this.service = service; }

    //Setter for the linked User
    public void setUser(User user) { this.user = user; }
}