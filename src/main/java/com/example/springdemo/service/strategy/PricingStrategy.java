package com.example.springdemo.service.strategy;

import com.example.springdemo.entity.Order;
import com.example.springdemo.entity.User;

import java.math.BigDecimal;

public interface PricingStrategy {
    
    BigDecimal calculatePrice(Order order, User user);
    
    String getStrategyName();
    
    boolean isApplicable(User user, Order order);
}
