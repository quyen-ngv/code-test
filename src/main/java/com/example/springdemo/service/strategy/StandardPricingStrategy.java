package com.example.springdemo.service.strategy;

import com.example.springdemo.annotation.LogExecutionTime;
import com.example.springdemo.entity.Order;
import com.example.springdemo.entity.User;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class StandardPricingStrategy implements PricingStrategy {
    
    @Override
    @LogExecutionTime
    public BigDecimal calculatePrice(Order order, User user) {
        return order.getTotalAmount();
    }
    
    @Override
    public String getStrategyName() {
        return "STANDARD";
    }
    
    @Override
    public boolean isApplicable(User user, Order order) {
        return user.getRole() == User.UserRole.CUSTOMER || user.getRole() == User.UserRole.GUEST;
    }
}
