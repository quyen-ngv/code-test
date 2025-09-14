package com.example.springdemo.event;

import com.example.springdemo.entity.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationEventConsumer {
    
    @KafkaListener(topics = "notification-events", groupId = "notification-consumer-group")
    public void handleNotificationEvent(@Payload Notification notification, 
                                       @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                                       @Header(KafkaHeaders.RECEIVED_KEY) String key) {
        
        log.info("Received notification event: {} for notification: {} from topic: {}", 
                key, notification.getId(), topic);
        
        try {
            switch (key) {
                case "NOTIFICATION_CREATED":
                    handleNotificationCreated(notification);
                    break;
                case "NOTIFICATION_READ":
                    handleNotificationRead(notification);
                    break;
                default:
                    log.warn("Unknown notification event type: {}", key);
            }
        } catch (Exception e) {
            log.error("Error processing notification event: {}", e.getMessage(), e);
        }
    }
    
    private void handleNotificationCreated(Notification notification) {
        log.info("Processing notification created event for notification: {}", notification.getId());
        
        // Additional business logic for notification creation
        // For example: send email, push notification, etc.
        
        log.info("Notification creation processing completed for: {}", notification.getId());
    }
    
    private void handleNotificationRead(Notification notification) {
        log.info("Processing notification read event for notification: {}", notification.getId());
        
        // Additional business logic for notification read
        // For example: update analytics, trigger follow-up actions, etc.
        
        log.info("Notification read processing completed for: {}", notification.getId());
    }
}
