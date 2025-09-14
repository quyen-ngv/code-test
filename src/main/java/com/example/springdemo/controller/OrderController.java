package com.example.springdemo.controller;

import com.example.springdemo.entity.Order;
import com.example.springdemo.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    
    private final OrderService orderService;
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest request) {
        log.info("Creating order for user: {} with products: {}", request.getUserId(), request.getProductIds());
        
        try {
            Order order = orderService.createOrder(
                    request.getUserId(), 
                    request.getProductIds(), 
                    request.getQuantities()
            );
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            log.error("Error creating order: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{orderId}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long orderId, 
                                                  @RequestBody Map<String, String> request) {
        log.info("Updating order status for order: {} to {}", orderId, request.get("status"));
        
        try {
            Order.OrderStatus status = Order.OrderStatus.valueOf(request.get("status"));
            Order order = orderService.updateOrderStatus(orderId, status);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            log.error("Error updating order status: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{orderId}/payment")
    public ResponseEntity<Order> processPayment(@PathVariable Long orderId, 
                                               @RequestBody Map<String, String> request) {
        log.info("Processing payment for order: {} with status: {}", orderId, request.get("paymentStatus"));
        
        try {
            Order.PaymentStatus paymentStatus = Order.PaymentStatus.valueOf(request.get("paymentStatus"));
            Order order = orderService.processPayment(orderId, paymentStatus);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            log.error("Error processing payment: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable Long userId) {
        log.info("Getting orders for user: {}", userId);
        
        List<Order> orders = orderService.getOrdersByUser(userId);
        return ResponseEntity.ok(orders);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Order>> getOrdersByStatus(@PathVariable String status) {
        log.info("Getting orders with status: {}", status);
        
        try {
            Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status);
            List<Order> orders = orderService.getOrdersByStatus(orderStatus);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            log.error("Error getting orders by status: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<Order> getOrderByNumber(@PathVariable String orderNumber) {
        log.info("Getting order by number: {}", orderNumber);
        
        Optional<Order> order = orderService.getOrderByNumber(orderNumber);
        return order.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    // Inner class for request DTO
    public static class CreateOrderRequest {
        private Long userId;
        private List<Long> productIds;
        private List<Integer> quantities;
        
        // Getters and setters
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        
        public List<Long> getProductIds() { return productIds; }
        public void setProductIds(List<Long> productIds) { this.productIds = productIds; }
        
        public List<Integer> getQuantities() { return quantities; }
        public void setQuantities(List<Integer> quantities) { this.quantities = quantities; }
    }
}
