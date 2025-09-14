package com.example.springdemo.service;

import com.example.springdemo.entity.User;
import com.example.springdemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    
    private final UserRepository userRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final NotificationService notificationService;
    
    @Transactional
    public User createUser(String username, String email, String firstName, String lastName, User.UserRole role) {
        log.info("Creating user: {}", username);
        
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }
        
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }
        
        User user = User.builder()
                .username(username)
                .email(email)
                .firstName(firstName)
                .lastName(lastName)
                .role(role)
                .status(User.UserStatus.ACTIVE)
                .build();
        
        User savedUser = userRepository.save(user);
        
        // Publish user event to Kafka
        publishUserEvent(savedUser, "USER_CREATED");
        
        // Send welcome notification
        notificationService.sendSystemAlert(savedUser, "Welcome!", 
                String.format("Welcome to our platform, %s!", savedUser.getFirstName()));
        
        log.info("User created successfully: {}", savedUser.getUsername());
        return savedUser;
    }
    
    @Transactional
    public User updateUserStatus(Long userId, User.UserStatus status) {
        log.info("Updating user status for user: {} to {}", userId, status);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        User.UserStatus oldStatus = user.getStatus();
        user.setStatus(status);
        
        User savedUser = userRepository.save(user);
        
        // Publish user event to Kafka
        publishUserEvent(savedUser, "USER_STATUS_CHANGED");
        
        // Send notification about status change
        notificationService.sendSystemAlert(savedUser, "Account Status Update", 
                String.format("Your account status has been changed to %s", status));
        
        return savedUser;
    }
    
    @Transactional
    public User updateUserRole(Long userId, User.UserRole role) {
        log.info("Updating user role for user: {} to {}", userId, role);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        User.UserRole oldRole = user.getRole();
        user.setRole(role);
        
        User savedUser = userRepository.save(user);
        
        // Publish user event to Kafka
        publishUserEvent(savedUser, "USER_ROLE_CHANGED");
        
        // Send notification about role change
        notificationService.sendSystemAlert(savedUser, "Role Update", 
                String.format("Your role has been changed from %s to %s", oldRole, role));
        
        return savedUser;
    }
    
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public List<User> getUsersByRole(User.UserRole role) {
        return userRepository.findByRole(role);
    }
    
    public List<User> getUsersByStatus(User.UserStatus status) {
        return userRepository.findByStatus(status);
    }
    
    public Long getUserCountByRole(User.UserRole role) {
        return userRepository.countByRole(role);
    }
    
    private void publishUserEvent(User user, String eventType) {
        try {
            kafkaTemplate.send("user-events", eventType, user);
            log.info("Published user event: {} for user: {}", eventType, user.getUsername());
        } catch (Exception e) {
            log.error("Failed to publish user event: {}", e.getMessage());
        }
    }
}
