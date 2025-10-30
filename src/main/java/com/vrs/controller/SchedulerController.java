package com.vrs.controller;

import com.vrs.scheduler.NotificationScheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/scheduler")
public class SchedulerController {

    @Autowired
    private NotificationScheduler notificationScheduler;

    @GetMapping("/trigger")
    public String triggerNotificationJob() {
        notificationScheduler.runNotificationJob();
        return "Notification job triggered manually.";
    }
}