package com.example.springdemo.observer;

import org.springframework.context.ApplicationEvent;

public class UserEvent extends ApplicationEvent {
    
    private final String eventType;
    private final Object userData;
    
    public UserEvent(Object source, String eventType, Object userData) {
        super(source);
        this.eventType = eventType;
        this.userData = userData;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public Object getUserData() {
        return userData;
    }
}
