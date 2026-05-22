package com.beautysalon.appointment_booking_system.service;

import com.beautysalon.appointment_booking_system.model.Employee;
import com.beautysalon.appointment_booking_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public void saveEmployee(Employee employee) {

        employee.setRole("EMPLOYEE");
        if (employee.getPassword() == null || employee.getPassword().isEmpty()) {
            employee.setPassword("Staff123");
        }
        employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}