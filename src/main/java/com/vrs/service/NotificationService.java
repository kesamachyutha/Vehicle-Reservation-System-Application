package com.vrs.service;

import com.vrs.exception.NotificationServiceException;
import com.vrs.model.Vehicle;
import com.vrs.model.User;
import com.vrs.repository.VehicleRepository;
import com.vrs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public void sendNotifications() {
        try {
            LocalDate today = LocalDate.now();
            LocalDate thresholdDate = today.plusDays(15);
            LocalDate serviceThreshold = today.plusDays(15);

            List<Vehicle> insuranceExpiring = vehicleRepository.findByInsuranceExpiryDateBetween(today, thresholdDate);
            List<Vehicle> serviceDue = vehicleRepository.findByServiceDueDateBetween(today, thresholdDate);

            System.out.println("Sending notifications for vehicles:");

            for (Vehicle v : insuranceExpiring) {
                System.out.println("Insurance expiring soon for vehicle: " + v.getVehicleNumber());
                // Call your notification logic here
            }

            for (Vehicle v : serviceDue) {
                System.out.println("Service due soon for vehicle: " + v.getVehicleNumber());
                // Call your notification logic here
            }

        } catch (Exception e) {
            throw new NotificationServiceException("Failed to send notifications", e);
        }
    }

    @Autowired
    private UserRepository userRepository;

    public void sendNotificationToAllUsers(String message) {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            sendNotification(user.getEmail(), message);
        }
    }

    private void sendNotification(String email, String message) {
        System.out.println("Sending notification to " + email + ": " + message);
    }

}
