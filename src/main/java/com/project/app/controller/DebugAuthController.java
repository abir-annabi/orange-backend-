package com.project.app.controller;

import com.project.app.config.JwtUtils;
import com.project.app.entity.User;
import com.project.app.repository.UserRepository;
import com.project.app.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/debug-auth")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201"}, allowCredentials = "true")
public class DebugAuthController {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserDetailsServiceImpl userDetailsService;
    
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> debugLogin(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String username = request.get("username");
        String password = request.get("password");
        
        try {
            // Étape 1: Vérifier si l'utilisateur existe
            User user = userRepository.findByUsername(username).orElse(null);
            if (user == null) {
                response.put("error", "Utilisateur non trouvé");
                response.put("step", "1 - Recherche utilisateur");
                return ResponseEntity.badRequest().body(response);
            }
            response.put("step1", "✅ Utilisateur trouvé: " + user.getUsername());
            
            // Étape 2: Vérifier le mot de passe
            boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());
            if (!passwordMatches) {
                response.put("error", "Mot de passe incorrect");
                response.put("step", "2 - Vérification mot de passe");
                response.put("providedPassword", password);
                response.put("encodedPassword", user.getPassword());
                return ResponseEntity.badRequest().body(response);
            }
            response.put("step2", "✅ Mot de passe correct");
            
            // Étape 3: Tester UserDetailsService
            try {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                response.put("step3", "✅ UserDetailsService OK: " + userDetails.getUsername());
            } catch (Exception e) {
                response.put("error", "Erreur UserDetailsService: " + e.getMessage());
                response.put("step", "3 - UserDetailsService");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Étape 4: Tester AuthenticationManager
            try {
                Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
                );
                response.put("step4", "✅ AuthenticationManager OK");
                
                // Étape 5: Générer le token
                User authenticatedUser = (User) authentication.getPrincipal();
                String jwt = jwtUtils.generateToken(authenticatedUser);
                
                response.put("success", true);
                response.put("token", jwt);
                response.put("type", "Bearer");
                response.put("username", authenticatedUser.getUsername());
                response.put("email", authenticatedUser.getEmail());
                
                return ResponseEntity.ok(response);
                
            } catch (Exception e) {
                response.put("error", "Erreur AuthenticationManager: " + e.getMessage());
                response.put("step", "4 - AuthenticationManager");
                response.put("exceptionClass", e.getClass().getSimpleName());
                return ResponseEntity.badRequest().body(response);
            }
            
        } catch (Exception e) {
            response.put("error", "Erreur générale: " + e.getMessage());
            response.put("exceptionClass", e.getClass().getSimpleName());
            return ResponseEntity.badRequest().body(response);
        }
    }
}