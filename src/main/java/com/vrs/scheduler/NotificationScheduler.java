package com.vrs.scheduler;

import com.vrs.model.SparePart;
import com.vrs.service.NotificationService;
import com.vrs.service.SparePartService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificationScheduler {

    private static final Logger logger = LoggerFactory.getLogger(NotificationScheduler.class);

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private SparePartService sparePartService;

    @Scheduled(cron = "0  */5 * * * ?")
    public void runNotificationJob() {
        logger.info("🔔 Scheduled notification job started.");

        try {
            notificationService.sendNotifications();
            logger.info("Insurance and service due notifications sent successfully.");
        } catch (Exception e) {
            logger.error("Error while sending notifications: {}", e.getMessage(), e);
        }

        try {
            List<SparePart> lowStockParts = sparePartService.getLowStockParts();
            if (lowStockParts.isEmpty()) {
                logger.info("No low stock spare parts found.");
            } else {
                lowStockParts.forEach(part ->
                        logger.warn("🔧 Low stock alert: {} at branch {} | Quantity: {} | Min Required: {}",
                                part.getName(),
                                part.getBranch().getName(),
                                part.getQuantity(),
                                part.getMinimumThreshold())
                );
            }
        } catch (Exception e) {
            logger.error("Error while checking spare part stock levels: {}", e.getMessage(), e);
        }

        logger.info("✅ Scheduled notification job completed.");
    }
}
