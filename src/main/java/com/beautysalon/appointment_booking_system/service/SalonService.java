package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.Service;
import com.beautysalon.appointment_booking_system.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class SalonService {

    @Autowired
    private ServiceRepository serviceRepository;

    //Adds or updates a service in the database
    public void saveService(Service service) {
        serviceRepository.save(service);
    }

    //Deletes a service from the database by its ID
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }

    //Returns all services (Used by the customer viewing page)
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    //Finds a service by its name (Used during booking checkout)
    public Optional<Service> getServiceByName(String name) {
        return serviceRepository.findByName(name);
    }

    public Optional<Service> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }
}