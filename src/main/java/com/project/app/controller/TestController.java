package com.project.app.controller;

import com.project.app.entity.User;
import com.project.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201"}, allowCredentials = "true")
public class TestController {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @GetMapping("/users")
    public ResponseEntity<Map<String, Object>> getUsers() {
        List<User> users = userRepository.findAll();
        Map<String, Object> response = new HashMap<>();
        response.put("count", users.size());
        response.put("users", users.stream().map(u -> {
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", u.getId());
            userInfo.put("username", u.getUsername());
            userInfo.put("email", u.getEmail());
            return userInfo;
        }).toList());
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/create-test-user")
    public ResponseEntity<Map<String, Object>> createTestUser() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Vérifier si l'utilisateur existe déjà
            if (userRepository.existsByUsername("testuser")) {
                response.put("message", "L'utilisateur testuser existe déjà");
                response.put("success", false);
                return ResponseEntity.ok(response);
            }
            
            // Créer l'utilisateur
            User testUser = new User();
            testUser.setUsername("testuser");
            testUser.setEmail("test@example.com");
            testUser.setPassword(passwordEncoder.encode("password123"));
            
            testUser = userRepository.save(testUser);
            
            response.put("message", "Utilisateur testuser créé avec succès");
            response.put("success", true);
            response.put("userId", testUser.getId());
            
        } catch (Exception e) {
            response.put("message", "Erreur lors de la création: " + e.getMessage());
            response.put("success", false);
        }
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/test-password")
    public ResponseEntity<Map<String, Object>> testPassword(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        
        Map<String, Object> response = new HashMap<>();
        
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            response.put("message", "Utilisateur non trouvé");
            response.put("success", false);
        } else {
            boolean matches = passwordEncoder.matches(password, user.getPassword());
            response.put("message", matches ? "Mot de passe correct" : "Mot de passe incorrect");
            response.put("success", matches);
            response.put("encodedPassword", user.getPassword());
        }
        
        return ResponseEntity.ok(response);
    }
}