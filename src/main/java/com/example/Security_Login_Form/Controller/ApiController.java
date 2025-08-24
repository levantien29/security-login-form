package com.example.Security_Login_Form.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api")
public class ApiController {
    @GetMapping("/read/data")
    public ResponseEntity<Map<String, Object>> readData() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Data read successfully");
        response.put("data", "This is protected data that requires READ_DATA authority");
        response.put("timestamp", LocalDateTime.now());
        response.put("user", auth.getName());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/write/data")
    public ResponseEntity<Map<String, Object>> writeData(@RequestBody(required = false) Map<String, Object> payload) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Data written successfully");
        response.put("writtenBy", auth.getName());
        response.put("timestamp", LocalDateTime.now());
        response.put("payload", payload != null ? payload : "No data provided");

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/data/{id}")
    public ResponseEntity<Map<String, Object>> deleteData(@PathVariable String id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Data with ID " + id + " deleted successfully");
        response.put("deletedBy", auth.getName());
        response.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/info")
    public ResponseEntity<Map<String, Object>> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("username", auth.getName());
        userInfo.put("authorities", auth.getAuthorities());
        userInfo.put("authenticated", auth.isAuthenticated());
        userInfo.put("principal", auth.getPrincipal().toString());
        userInfo.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(userInfo);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", LocalDateTime.now());
        health.put("service", "Spring Security Demo API");
        health.put("version", "1.0.0");

        return ResponseEntity.ok(health);
    }
}
