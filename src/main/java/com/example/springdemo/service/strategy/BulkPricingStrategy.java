package com.example.springdemo.service.strategy;

import com.example.springdemo.entity.Order;
import com.example.springdemo.entity.User;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BulkPricingStrategy implements PricingStrategy {
    
    private static final BigDecimal BULK_DISCOUNT = new BigDecimal("0.10"); // 10% discount
    private static final BigDecimal BULK_THRESHOLD = new BigDecimal("1000.00");
    
    @Override
    public BigDecimal calculatePrice(Order order, User user) {
        BigDecimal originalAmount = order.getTotalAmount();
        
        if (originalAmount.compareTo(BULK_THRESHOLD) >= 0) {
            BigDecimal discount = originalAmount.multiply(BULK_DISCOUNT);
            return originalAmount.subtract(discount);
        }
        
        return originalAmount;
    }
    
    @Override
    public String getStrategyName() {
        return "BULK";
    }
    
    @Override
    public boolean isApplicable(User user, Order order) {
        return order.getTotalAmount().compareTo(BULK_THRESHOLD) >= 0;
    }
}
