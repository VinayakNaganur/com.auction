package com.auction.com.auction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auction.com.auction.dto.ApiResponse;
import com.auction.com.auction.dto.UserInformationRequest;
import com.auction.com.auction.dto.UserInformationResponse;
import com.auction.com.auction.service.UserInformationService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/user-info")
public class UserInformationController {
    
    @Autowired
    private UserInformationService userInformationService;
    
    @PostMapping
    public ResponseEntity<?> createUserInformation(@Valid @RequestBody UserInformationRequest request) {
        try {
            UserInformationResponse response = userInformationService.createUserInformation(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getUserInformation() {
        try {
            UserInformationResponse response = userInformationService.getUserInformation();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @PutMapping
    public ResponseEntity<?> updateUserInformation(@Valid @RequestBody UserInformationRequest request) {
        try {
            UserInformationResponse response = userInformationService.updateUserInformation(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @DeleteMapping
    public ResponseEntity<?> deleteUserInformation() {
        try {
            userInformationService.deleteUserInformation();
            return ResponseEntity.ok(new ApiResponse(true, "User information deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/exists")
    public ResponseEntity<?> checkUserInformationExists() {
        try {
            boolean exists = userInformationService.hasUserInformation();
            return ResponseEntity.ok(new ApiResponse(true, "User information exists: " + exists));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
