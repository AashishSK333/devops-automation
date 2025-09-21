package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Sample Spring Boot Application
 * 
 * A minimal Spring Boot web application for testing the CI Pipeline Generation Agent.
 * This application demonstrates typical Java enterprise application structure.
 */
@SpringBootApplication
@RestController
@RequestMapping("/api")
public class DemoApplication {

    private final AtomicLong counter = new AtomicLong();
    private final List<User> users = new ArrayList<>();

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    /**
     * Home endpoint that returns basic application information
     */
    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Welcome to the Sample Spring Boot Application!");
        response.put("version", "1.0.0");
        response.put("status", "running");
        response.put("timestamp", LocalDateTime.now());
        response.put("java_version", System.getProperty("java.version"));
        response.put("spring_boot_version", getClass().getPackage().getImplementationVersion());
        
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint for monitoring and load balancers
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", LocalDateTime.now());
        health.put("version", "1.0.0");
        health.put("uptime", "Available");
        
        return ResponseEntity.ok(health);
    }

    /**
     * Get all users endpoint
     */
    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getUsers() {
        // Initialize with sample data if empty
        if (users.isEmpty()) {
            initializeSampleUsers();
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("users", users);
        response.put("total", users.size());
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(response);
    }

    /**
     * Create a new user endpoint
     */
    @PostMapping("/users")
    public ResponseEntity<Map<String, Object>> createUser(@Valid @RequestBody CreateUserRequest request) {
        User newUser = new User(
            counter.incrementAndGet(),
            request.getName(),
            request.getEmail(),
            request.getRole() != null ? request.getRole() : "user",
            LocalDateTime.now()
        );
        
        users.add(newUser);
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User created successfully");
        response.put("user", newUser);
        response.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get user by ID endpoint
     */
    @GetMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable Long id) {
        Optional<User> user = users.stream()
            .filter(u -> u.getId().equals(id))
            .findFirst();
        
        if (user.isPresent()) {
            Map<String, Object> response = new HashMap<>();
            response.put("user", user.get());
            response.put("timestamp", LocalDateTime.now());
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "User not found");
            response.put("status_code", 404);
            response.put("timestamp", LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * Get application statistics endpoint
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total_users", users.size());
        stats.put("requests_served", counter.get());
        stats.put("uptime_hours", 24); // Mock value
        stats.put("memory_usage_mb", Runtime.getRuntime().totalMemory() / 1024 / 1024);
        stats.put("free_memory_mb", Runtime.getRuntime().freeMemory() / 1024 / 1024);
        stats.put("timestamp", LocalDateTime.now());
        
        return ResponseEntity.ok(stats);
    }

    /**
     * Initialize sample users for demonstration
     */
    private void initializeSampleUsers() {
        users.add(new User(counter.incrementAndGet(), "Alice Johnson", "alice@example.com", "developer", LocalDateTime.now()));
        users.add(new User(counter.incrementAndGet(), "Bob Smith", "bob@example.com", "designer", LocalDateTime.now()));
        users.add(new User(counter.incrementAndGet(), "Carol White", "carol@example.com", "manager", LocalDateTime.now()));
    }

    /**
     * User model class
     */
    public static class User {
        private Long id;
        private String name;
        private String email;
        private String role;
        private LocalDateTime createdAt;

        public User() {}

        public User(Long id, String name, String email, String role, LocalDateTime createdAt) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.role = role;
            this.createdAt = createdAt;
        }

        // Getters and setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        
        public LocalDateTime getCreatedAt() { return createdAt; }
        public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    }

    /**
     * Request model for creating users
     */
    public static class CreateUserRequest {
        @NotBlank(message = "Name is required")
        private String name;
        
        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        private String email;
        
        private String role;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}