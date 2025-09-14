package com.example.springdemo.event;

import com.example.springdemo.entity.User;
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
public class UserEventConsumer {
    
    @KafkaListener(topics = "user-events", groupId = "user-consumer-group")
    public void handleUserEvent(@Payload User user, 
                               @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                               @Header(KafkaHeaders.RECEIVED_KEY) String key) {
        
        log.info("Received user event: {} for user: {} from topic: {}", 
                key, user.getUsername(), topic);
        
        try {
            switch (key) {
                case "USER_CREATED":
                    handleUserCreated(user);
                    break;
                case "USER_STATUS_CHANGED":
                    handleUserStatusChanged(user);
                    break;
                case "USER_ROLE_CHANGED":
                    handleUserRoleChanged(user);
                    break;
                default:
                    log.warn("Unknown user event type: {}", key);
            }
        } catch (Exception e) {
            log.error("Error processing user event: {}", e.getMessage(), e);
        }
    }
    
    private void handleUserCreated(User user) {
        log.info("Processing user created event for user: {}", user.getUsername());
        
        // Additional business logic for user creation
        // For example: send welcome email, create user profile, etc.
        
        log.info("User creation processing completed for: {}", user.getUsername());
    }
    
    private void handleUserStatusChanged(User user) {
        log.info("Processing user status changed event for user: {}", user.getUsername());
        
        // Additional business logic for status change
        // For example: update user session, send status change email, etc.
        
        log.info("User status change processing completed for: {}", user.getUsername());
    }
    
    private void handleUserRoleChanged(User user) {
        log.info("Processing user role changed event for user: {}", user.getUsername());
        
        // Additional business logic for role change
        // For example: update permissions, send role change notification, etc.
        
        log.info("User role change processing completed for: {}", user.getUsername());
    }
}
