package com.example.springdemo.observer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventListener {
    
    @EventListener
    public void handleNotificationEvent(NotificationEvent notificationEvent) {
        log.info("Received notification event: {} with data: {}", 
                notificationEvent.getEventType(), notificationEvent.getNotificationData());
        
        try {
            switch (notificationEvent.getEventType()) {
                case "NOTIFICATION_CREATED":
                    handleNotificationCreated(notificationEvent);
                    break;
                case "NOTIFICATION_READ":
                    handleNotificationRead(notificationEvent);
                    break;
                default:
                    log.warn("Unknown notification event type: {}", notificationEvent.getEventType());
            }
        } catch (Exception e) {
            log.error("Error handling notification event: {}", e.getMessage(), e);
        }
    }
    
    private void handleNotificationCreated(NotificationEvent notificationEvent) {
        log.info("Processing notification created event");
        // Additional business logic for notification creation
    }
    
    private void handleNotificationRead(NotificationEvent notificationEvent) {
        log.info("Processing notification read event");
        // Additional business logic for notification read
    }
}
