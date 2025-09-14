package com.example.springdemo.observer;

import org.springframework.context.ApplicationEvent;

public class OrderEvent extends ApplicationEvent {
    
    private final String eventType;
    private final Object orderData;
    
    public OrderEvent(Object source, String eventType, Object orderData) {
        super(source);
        this.eventType = eventType;
        this.orderData = orderData;
    }
    
    public String getEventType() {
        return eventType;
    }
    
    public Object getOrderData() {
        return orderData;
    }
}
