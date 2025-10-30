package com.vrs.controller;

import com.vrs.scheduler.NotificationScheduler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SchedulerControllerTest {

    @InjectMocks
    private SchedulerController schedulerController;

    @Mock
    private NotificationScheduler notificationScheduler;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ✅ Positive Test: Trigger Notification Job
    @Test
    void testTriggerNotificationJob() {
        doNothing().when(notificationScheduler).runNotificationJob();

        String response = schedulerController.triggerNotificationJob();

        assertEquals("Notification job triggered manually.", response);
        verify(notificationScheduler, times(1)).runNotificationJob();
    }
}
