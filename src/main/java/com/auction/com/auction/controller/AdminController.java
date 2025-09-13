package com.auction.com.auction.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auction.com.auction.dto.AdminUserInfoResponse;
import com.auction.com.auction.dto.ApiResponse;
import com.auction.com.auction.dto.PointsUpdateRequest;
import com.auction.com.auction.dto.StatusUpdateRequest;
import com.auction.com.auction.service.AdminService;


@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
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
    
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            AdminUserInfoResponse user = adminService.getUserInformationById(id);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    @PutMapping("/points/{id}/add")
    public ResponseEntity<?> addPoints(@PathVariable Long id, @RequestBody PointsUpdateRequest request) {
        try {
            AdminUserInfoResponse user = adminService.addPoints(id, request);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }


    
    @PutMapping("/users/{id}/status")
    public ResponseEntity<?> updateUserStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        try {
            AdminUserInfoResponse user = adminService.updateUserStatus(id, request);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/users/pending")
    public ResponseEntity<?> getPendingUsers() {
        try {
            List<AdminUserInfoResponse> pendingUsers = adminService.getPendingUserInformation();
            return ResponseEntity.ok(pendingUsers);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/users/approved")
    public ResponseEntity<?> getApprovedUsers() {
        try {
            List<AdminUserInfoResponse> approvedUsers = adminService.getApprovedUserInformation();
            return ResponseEntity.ok(approvedUsers);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    @GetMapping("/stats")
    public ResponseEntity<?> getAdminStats() {
        try {
            long totalUsers = adminService.getTotalUsersCount();
            long pendingUsers = adminService.getPendingUsersCount();
            long approvedUsers = adminService.getApprovedUsersCount();
            
            return ResponseEntity.ok(new AdminStatsResponse(totalUsers, pendingUsers, approvedUsers));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
    
    // Inner class for stats response
    public static class AdminStatsResponse {
        private long totalUsers;
        private long pendingUsers;
        private long approvedUsers;
        
        public AdminStatsResponse(long totalUsers, long pendingUsers, long approvedUsers) {
            this.totalUsers = totalUsers;
            this.pendingUsers = pendingUsers;
            this.approvedUsers = approvedUsers;
        }
        
        public long getTotalUsers() {
            return totalUsers;
        }
        
        public void setTotalUsers(long totalUsers) {
            this.totalUsers = totalUsers;
        }
        
        public long getPendingUsers() {
            return pendingUsers;
        }
        
        public void setPendingUsers(long pendingUsers) {
            this.pendingUsers = pendingUsers;
        }
        
        public long getApprovedUsers() {
            return approvedUsers;
        }
        
        public void setApprovedUsers(long approvedUsers) {
            this.approvedUsers = approvedUsers;
        }
    }
}
