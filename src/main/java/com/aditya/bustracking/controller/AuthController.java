package com.aditya.bustracking.controller;

import com.aditya.bustracking.Dto.AuthRequest;
import com.aditya.bustracking.Dto.AuthResponse;
import com.aditya.bustracking.JwtToken.JwtUtil;
import com.aditya.bustracking.Model.User;
import com.aditya.bustracking.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // 🔹 LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest authRequest) {
        try {
            System.out.println("Called");
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );

            Optional<User> userOpt = userService.findByUsername(authRequest.getUsername());
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

                AuthResponse response = new AuthResponse(
                        token,
                        user.getUsername(),
                        user.getPhoneNumber(),
                        user.getRole(),
                        user.getName()
                );

                return ResponseEntity.ok(response);
            }

            return ResponseEntity.badRequest().body("User not found");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }
    }

    // 🔹 REGISTER (Admin/Driver/Student)
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody User newUser) {
        try {
            if (userService.findByUsername(newUser.getUsername()).isPresent()) {
                return ResponseEntity.badRequest().body("Username already exists!");
            }

            if (userService.findByEmail(newUser.getPhoneNumber()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already registered!");
            }

            // ✅ Do NOT encode here — UserService will do it
            newUser.setCreatedAt(LocalDateTime.now());
            newUser.setUpdatedAt(LocalDateTime.now());

            User savedUser = userService.createUser(newUser);
            return ResponseEntity.ok(savedUser);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error during registration: " + e.getMessage());
        }
    }

}
