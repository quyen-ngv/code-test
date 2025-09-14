package com.example.springdemo.service.factory;

import com.example.springdemo.entity.User;
import com.example.springdemo.service.strategy.PricingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ServiceFactory {
    
    private final List<PricingStrategy> pricingStrategies;
    
    @Autowired
    public ServiceFactory(List<PricingStrategy> pricingStrategies) {
        this.pricingStrategies = pricingStrategies;
    }
    
    public PricingStrategy getPricingStrategy(User user, com.example.springdemo.entity.Order order) {
        return pricingStrategies.stream()
                .filter(strategy -> strategy.isApplicable(user, order))
                .findFirst()
                .orElse(pricingStrategies.get(0)); // Default to first strategy
    }
    
    public User.UserRole getUserRole(String roleString) {
        try {
            return User.UserRole.valueOf(roleString.toUpperCase());
        } catch (IllegalArgumentException e) {
            return User.UserRole.GUEST;
        }
    }
    
    public String generateOrderNumber() {
        return "ORD-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 1000);
    }
    
    public String generateNotificationId() {
        return "NOTIF-" + System.currentTimeMillis();
    }
}
