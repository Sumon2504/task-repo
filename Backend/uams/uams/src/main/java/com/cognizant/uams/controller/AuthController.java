package com.cognizant.uams.controller;

import com.cognizant.uams.entity.User;
import com.cognizant.uams.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Login successful");
                response.put("role", user.getRole().name());
                response.put("isFirstLogin", user.isFirstLogin()); // NEW: Tells the frontend if a password change is required
                response.put("fullName", user.getFullName());

                if (user.getStudent() != null) {
                    response.put("studentId", user.getStudent().getStudentId());
                }

                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        }

        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("message", "Invalid username or password");
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }

    // NEW: Endpoint to handle mandatory password changes
    @PostMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String oldPassword = payload.get("oldPassword");
        String newPassword = payload.get("newPassword");

        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // Verify the old password before allowing the change
            if (passwordEncoder.matches(oldPassword, user.getPassword())) {
                user.setPassword(passwordEncoder.encode(newPassword));
                user.setFirstLogin(false); // Flag is cleared!
                userRepository.save(user);

                Map<String, String> response = new HashMap<>();
                response.put("message", "Password updated successfully");
                return new ResponseEntity<>(response, HttpStatus.OK);
            }
        }

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", "Invalid credentials");
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }
}