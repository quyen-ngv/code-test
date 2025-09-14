package com.example.springdemo.observer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {
    
    @EventListener
    public void handleOrderEvent(OrderEvent orderEvent) {
        log.info("Received order event: {} with data: {}", 
                orderEvent.getEventType(), orderEvent.getOrderData());
        
        try {
            switch (orderEvent.getEventType()) {
                case "ORDER_CREATED":
                    handleOrderCreated(orderEvent);
                    break;
                case "ORDER_STATUS_CHANGED":
                    handleOrderStatusChanged(orderEvent);
                    break;
                case "PAYMENT_PROCESSED":
                    handlePaymentProcessed(orderEvent);
                    break;
                default:
                    log.warn("Unknown order event type: {}", orderEvent.getEventType());
            }
        } catch (Exception e) {
            log.error("Error handling order event: {}", e.getMessage(), e);
        }
    }
    
    private void handleOrderCreated(OrderEvent orderEvent) {
        log.info("Processing order created event");
        // Additional business logic for order creation
    }
    
    private void handleOrderStatusChanged(OrderEvent orderEvent) {
        log.info("Processing order status changed event");
        // Additional business logic for status change
    }
    
    private void handlePaymentProcessed(OrderEvent orderEvent) {
        log.info("Processing payment processed event");
        // Additional business logic for payment processing
    }
}
