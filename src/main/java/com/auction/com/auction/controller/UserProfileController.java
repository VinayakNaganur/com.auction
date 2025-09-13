package com.auction.com.auction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auction.com.auction.dto.ApiResponse;
import com.auction.com.auction.security.UserPrincipal;


@RestController
@RequestMapping("/api/profile")
public class UserProfileController {
    
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUserProfile() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal)) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse(false, "User not authenticated"));
            }
            
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            
            UserProfileResponse profile = new UserProfileResponse();
            profile.setId(userPrincipal.getId());
            profile.setUsername(userPrincipal.getUsername());
            profile.setEmail(userPrincipal.getEmail());
            profile.setRoles(userPrincipal.getAuthorities().stream()
                    .map(authority -> authority.getAuthority())
                    .collect(java.util.stream.Collectors.toList()));
            profile.setPrimaryRole(determinePrimaryRole(profile.getRoles()));
            profile.setAdmin(userPrincipal.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN")));
            profile.setUser(userPrincipal.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals("ROLE_USER")));
            
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Error retrieving user profile: " + e.getMessage()));
        }
    }
    
    @GetMapping("/role")
    public ResponseEntity<?> getUserRole() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal)) {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse(false, "User not authenticated"));
            }
            
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            
            RoleResponse roleResponse = new RoleResponse();
            roleResponse.setUsername(userPrincipal.getUsername());
            roleResponse.setRoles(userPrincipal.getAuthorities().stream()
                    .map(authority -> authority.getAuthority())
                    .collect(java.util.stream.Collectors.toList()));
            roleResponse.setPrimaryRole(determinePrimaryRole(roleResponse.getRoles()));
            roleResponse.setAdmin(userPrincipal.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN")));
            roleResponse.setUser(userPrincipal.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals("ROLE_USER")));
            
            return ResponseEntity.ok(roleResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, "Error retrieving user role: " + e.getMessage()));
        }
    }
    
    private String determinePrimaryRole(java.util.List<String> roles) {
        if (roles == null || roles.isEmpty()) {
            return "ROLE_USER";
        }
        if (roles.contains("ROLE_ADMIN")) {
            return "ROLE_ADMIN";
        }
        return roles.get(0);
    }
    
    
    // Inner classes for responses
    public static class UserProfileResponse {
        private Long id;
        private String username;
        private String email;
        private java.util.List<String> roles;
        private String primaryRole;
        private boolean admin;
        private boolean user;
        
        // Getters and Setters
        public Long getId() {
            return id;
        }
        
        public void setId(Long id) {
            this.id = id;
        }
        
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public java.util.List<String> getRoles() {
            return roles;
        }
        
        public void setRoles(java.util.List<String> roles) {
            this.roles = roles;
        }
        
        public String getPrimaryRole() {
            return primaryRole;
        }
        
        public void setPrimaryRole(String primaryRole) {
            this.primaryRole = primaryRole;
        }
        
        public boolean isAdmin() {
            return admin;
        }
        
        public void setAdmin(boolean admin) {
            this.admin = admin;
        }
        
        public boolean isUser() {
            return user;
        }
        
        public void setUser(boolean user) {
            this.user = user;
        }
    }
    
    public static class RoleResponse {
        private String username;
        private java.util.List<String> roles;
        private String primaryRole;
        private boolean admin;
        private boolean user;
        
        // Getters and Setters
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public java.util.List<String> getRoles() {
            return roles;
        }
        
        public void setRoles(java.util.List<String> roles) {
            this.roles = roles;
        }
        
        public String getPrimaryRole() {
            return primaryRole;
        }
        
        public void setPrimaryRole(String primaryRole) {
            this.primaryRole = primaryRole;
        }
        
        public boolean isAdmin() {
            return admin;
        }
        
        public void setAdmin(boolean admin) {
            this.admin = admin;
        }
        
        public boolean isUser() {
            return user;
        }
        
        public void setUser(boolean user) {
            this.user = user;
        }
    }
}
