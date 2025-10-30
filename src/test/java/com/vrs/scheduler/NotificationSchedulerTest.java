package com.vrs.scheduler;

import com.vrs.model.Branch;
import com.vrs.model.SparePart;
import com.vrs.service.NotificationService;
import com.vrs.service.SparePartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class NotificationSchedulerTest {

    @InjectMocks
    private NotificationScheduler notificationScheduler;

    @Mock
    private NotificationService notificationService;

    @Mock
    private SparePartService sparePartService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRunNotificationJob_NoLowStockParts() {
        when(sparePartService.getLowStockParts()).thenReturn(Collections.emptyList());

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_WithLowStockParts() {
        SparePart part = new SparePart();
        part.setName("Brake Pad");
        part.setQuantity(2);
        part.setMinimumThreshold(5);
        Branch branch = new Branch();
        branch.setName("Koramangala");
        part.setBranch(branch);

        when(sparePartService.getLowStockParts()).thenReturn(List.of(part));

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_MultipleLowStockParts() {
        SparePart part1 = new SparePart();
        part1.setName("Brake Pad");
        part1.setQuantity(2);
        part1.setMinimumThreshold(5);
        part1.setBranch(new Branch());

        SparePart part2 = new SparePart();
        part2.setName("Oil Filter");
        part2.setQuantity(1);
        part2.setMinimumThreshold(3);
        part2.setBranch(new Branch());

        when(sparePartService.getLowStockParts()).thenReturn(List.of(part1, part2));

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_NullLowStockParts() {
        when(sparePartService.getLowStockParts()).thenReturn(null);

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_PartiallyFilledSparePart() {
        SparePart part = new SparePart(); // no name, quantity, etc.
        when(sparePartService.getLowStockParts()).thenReturn(List.of(part));

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_SparePartServiceFails() {
        doThrow(new RuntimeException("Stock check error")).when(sparePartService).getLowStockParts();

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications(); // updated
    }

    @Test
    void testRunNotificationJob_NotificationServiceFails() {
        when(sparePartService.getLowStockParts()).thenReturn(Collections.emptyList());
        doThrow(new RuntimeException("Notification error")).when(notificationService).sendNotifications();

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }

    @Test
    void testRunNotificationJob_BothServicesFail() {
        doThrow(new RuntimeException("Stock check error")).when(sparePartService).getLowStockParts();
        doThrow(new RuntimeException("Notification error")).when(notificationService).sendNotifications();

        notificationScheduler.runNotificationJob();

        verify(sparePartService, times(1)).getLowStockParts();
        verify(notificationService, times(1)).sendNotifications();
    }
}
