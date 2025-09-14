package com.example.springdemo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;
    
    @Enumerated(EnumType.STRING)
    private EventType eventType;
    
    @Column(columnDefinition = "TEXT")
    private String eventData;
    
    private String source;
    
    @CreationTimestamp
    private LocalDateTime timestamp;
    
    public enum EventType {
        ORDER_CREATED, ORDER_CONFIRMED, PAYMENT_PROCESSED, 
        ORDER_SHIPPED, ORDER_DELIVERED, ORDER_CANCELLED, 
        ORDER_REFUNDED, STATUS_CHANGED
    }
}
