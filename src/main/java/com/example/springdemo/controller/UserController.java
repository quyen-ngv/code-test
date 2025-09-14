package com.example.springdemo.controller;

import com.example.springdemo.entity.User;
import com.example.springdemo.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    
    private final UserService userService;
    
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserRequest request) {
        log.info("Creating user: {}", request.getUsername());
        
        try {
            User user = userService.createUser(
                    request.getUsername(),
                    request.getEmail(),
                    request.getFirstName(),
                    request.getLastName(),
                    User.UserRole.valueOf(request.getRole())
            );
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            log.error("Error creating user: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{userId}/status")
    public ResponseEntity<User> updateUserStatus(@PathVariable Long userId, 
                                                @RequestBody Map<String, String> request) {
        log.info("Updating user status for user: {} to {}", userId, request.get("status"));
        
        try {
            User.UserStatus status = User.UserStatus.valueOf(request.get("status"));
            User user = userService.updateUserStatus(userId, status);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            log.error("Error updating user status: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{userId}/role")
    public ResponseEntity<User> updateUserRole(@PathVariable Long userId, 
                                              @RequestBody Map<String, String> request) {
        log.info("Updating user role for user: {} to {}", userId, request.get("role"));
        
        try {
            User.UserRole role = User.UserRole.valueOf(request.get("role"));
            User user = userService.updateUserRole(userId, role);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            log.error("Error updating user role: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        log.info("Getting user by username: {}", username);
        
        Optional<User> user = userService.getUserByUsername(username);
        return user.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        log.info("Getting user by email: {}", email);
        
        Optional<User> user = userService.getUserByEmail(email);
        return user.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {
        log.info("Getting users by role: {}", role);
        
        try {
            User.UserRole userRole = User.UserRole.valueOf(role);
            List<User> users = userService.getUsersByRole(userRole);
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            log.error("Error getting users by role: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<User>> getUsersByStatus(@PathVariable String status) {
        log.info("Getting users by status: {}", status);
        
        try {
            User.UserStatus userStatus = User.UserStatus.valueOf(status);
            List<User> users = userService.getUsersByStatus(userStatus);
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            log.error("Error getting users by status: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/count/role/{role}")
    public ResponseEntity<Long> getUserCountByRole(@PathVariable String role) {
        log.info("Getting user count by role: {}", role);
        
        try {
            User.UserRole userRole = User.UserRole.valueOf(role);
            Long count = userService.getUserCountByRole(userRole);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            log.error("Error getting user count by role: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Inner class for request DTO
    public static class CreateUserRequest {
        private String username;
        private String email;
        private String firstName;
        private String lastName;
        private String role;
        
        // Getters and setters
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}
