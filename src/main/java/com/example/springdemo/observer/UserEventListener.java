package com.example.springdemo.observer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserEventListener {
    
    @EventListener
    public void handleUserEvent(UserEvent userEvent) {
        log.info("Received user event: {} with data: {}", 
                userEvent.getEventType(), userEvent.getUserData());
        
        try {
            switch (userEvent.getEventType()) {
                case "USER_CREATED":
                    handleUserCreated(userEvent);
                    break;
                case "USER_STATUS_CHANGED":
                    handleUserStatusChanged(userEvent);
                    break;
                case "USER_ROLE_CHANGED":
                    handleUserRoleChanged(userEvent);
                    break;
                default:
                    log.warn("Unknown user event type: {}", userEvent.getEventType());
            }
        } catch (Exception e) {
            log.error("Error handling user event: {}", e.getMessage(), e);
        }
    }
    
    private void handleUserCreated(UserEvent userEvent) {
        log.info("Processing user created event");
        // Additional business logic for user creation
    }
    
    private void handleUserStatusChanged(UserEvent userEvent) {
        log.info("Processing user status changed event");
        // Additional business logic for status change
    }
    
    private void handleUserRoleChanged(UserEvent userEvent) {
        log.info("Processing user role changed event");
        // Additional business logic for role change
    }
}
