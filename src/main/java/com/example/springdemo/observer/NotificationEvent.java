package com.example.springdemo.observer;

import org.springframework.context.ApplicationEvent;

public class NotificationEvent extends ApplicationEvent {
    
    private final String eventType;
    private final Object notificationData;
    
    public NotificationEvent(Object source, String eventType, Object notificationData) {
        super(source);
        this.eventType = eventType;
        this.notificationData = notificationData;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public Object getNotificationData() {
        return notificationData;
    }
}
