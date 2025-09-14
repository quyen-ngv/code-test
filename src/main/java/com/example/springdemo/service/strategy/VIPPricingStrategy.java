package com.example.springdemo.service.strategy;

import com.example.springdemo.entity.Order;
import com.example.springdemo.entity.User;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class VIPPricingStrategy implements PricingStrategy {
    
    private static final BigDecimal VIP_DISCOUNT = new BigDecimal("0.15"); // 15% discount
    
    @Override
    public BigDecimal calculatePrice(Order order, User user) {
        BigDecimal originalAmount = order.getTotalAmount();
        BigDecimal discount = originalAmount.multiply(VIP_DISCOUNT);
        return originalAmount.subtract(discount);
    }
    
    @Override
    public String getStrategyName() {
        return "VIP";
    }
    
    @Override
    public boolean isApplicable(User user, Order order) {
        return user.getRole() == User.UserRole.ADMIN || user.getRole() == User.UserRole.MANAGER;
    }
}
