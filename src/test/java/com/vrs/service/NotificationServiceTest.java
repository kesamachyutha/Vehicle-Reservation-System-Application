package com.vrs.service;

import com.vrs.exception.NotificationServiceException;
import com.vrs.model.User;
import com.vrs.model.Vehicle;
import com.vrs.repository.UserRepository;
import com.vrs.repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void testSendNotifications_withExpiringInsuranceAndServiceDue() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(15);

        Vehicle v1 = new Vehicle();
        v1.setVehicleNumber("ABC123");
        Vehicle v2 = new Vehicle();
        v2.setVehicleNumber("XYZ789");

        when(vehicleRepository.findByInsuranceExpiryDateBetween(today, threshold)).thenReturn(List.of(v1));
        when(vehicleRepository.findByServiceDueDateBetween(today, threshold)).thenReturn(List.of(v2));

        assertDoesNotThrow(() -> notificationService.sendNotifications());

        verify(vehicleRepository).findByInsuranceExpiryDateBetween(today, threshold);
        verify(vehicleRepository).findByServiceDueDateBetween(today, threshold);
    }

    @Test
    void testSendNotifications_withNoVehicles() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(15);

        when(vehicleRepository.findByInsuranceExpiryDateBetween(today, threshold)).thenReturn(List.of());
        when(vehicleRepository.findByServiceDueDateBetween(today, threshold)).thenReturn(List.of());

        assertDoesNotThrow(() -> notificationService.sendNotifications());
    }

    @Test
    void testSendNotifications_exceptionThrown() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(15);

        when(vehicleRepository.findByInsuranceExpiryDateBetween(today, threshold)).thenThrow(new RuntimeException("DB error"));

        assertThrows(NotificationServiceException.class, () -> notificationService.sendNotifications());
    }

    @Test
    void testSendNotificationToAllUsers() {
        User user1 = new User();
        user1.setEmail("user1@example.com");
        User user2 = new User();
        user2.setEmail("user2@example.com");

        when(userRepository.findAll()).thenReturn(List.of(user1, user2));

        notificationService.sendNotificationToAllUsers("Test Message");

        verify(userRepository).findAll();
    }

    @Test
    void testSendNotificationToAllUsers_noUsers() {
        when(userRepository.findAll()).thenReturn(List.of());

        notificationService.sendNotificationToAllUsers("Test Message");

        verify(userRepository).findAll();
    }
}
