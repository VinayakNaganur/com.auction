package com.auction.com.auction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auction.com.auction.dto.ApiResponse;
import com.auction.com.auction.dto.JwtResponse;
import com.auction.com.auction.dto.LoginResponse;
import com.auction.com.auction.dto.SigninRequest;
import com.auction.com.auction.dto.SignupRequest;
import com.auction.com.auction.service.AdminService;
import com.auction.com.auction.service.AuthService;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.auction.com.auction.dto.AdminUserInfoResponse;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;

    @Autowired
    private AdminService adminService;
    
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signupRequest) {
        try {
            JwtResponse jwtResponse = authService.signup(signupRequest);
            return ResponseEntity.ok(jwtResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    
    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody SigninRequest signinRequest) {
        try {
            LoginResponse loginResponse = authService.signin(signinRequest);
            return ResponseEntity.ok(loginResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Error: Invalid credentials!"));
        }
    }
    
    @PostMapping("/signin/legacy")
    public ResponseEntity<?> authenticateUserLegacy(@Valid @RequestBody SigninRequest signinRequest) {
        try {
            JwtResponse jwtResponse = authService.signinLegacy(signinRequest);
            return ResponseEntity.ok(jwtResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Error: Invalid credentials!"));
        }
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<AdminUserInfoResponse> users = adminService.getAllUserInformation();
            return ResponseEntity.ok(users);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
