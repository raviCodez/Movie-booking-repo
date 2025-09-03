package com.booking.demo.controller;

import com.booking.demo.dto.RegisterRequestDto;
import com.booking.demo.entity.User;
import com.booking.demo.repository.UserRepository;
import com.booking.demo.service.AuthenticationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationService authenticationService;
    @PostMapping("/registeradminuser")
    public ResponseEntity<com.booking.demo.entity.User> registerAdminUser(@RequestBody RegisterRequestDto registerRequestDto){
        return ResponseEntity.ok(authenticationService.registerAdminUser(registerRequestDto));
    }

    // 🔒 This endpoint will be secured via Spring Security (only admins allowed)
    @PostMapping("/register")
    public ResponseEntity<User> registerAdmin(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        //user.setUsername(Set.of("USER","ADMIN")); // Admin has both roles
        return ResponseEntity.ok(userRepository.save(user));
    }
}