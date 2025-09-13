package com.auction.com.auction.dto;

import java.time.LocalDateTime;
import java.util.List;

public class LoginResponse {
    
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private List<String> roles;
    private String primaryRole;
    private boolean isAdmin;
    private boolean isUser;
    private String message;
    private java.time.LocalDateTime signInTime;
    
    // Constructors
    public LoginResponse() {}
    
    public LoginResponse(String accessToken, Long id, String username, String email, List<String> roles, java.time.LocalDateTime signInTime) {
        this.token = accessToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
        this.primaryRole = determinePrimaryRole(roles);
        this.isAdmin = roles != null && roles.contains("ROLE_ADMIN");
        this.isUser = roles != null && roles.contains("ROLE_USER");
        this.message = generateWelcomeMessage(username, roles);
        this.signInTime = signInTime;
    }

    public java.time.LocalDateTime getSignInTime() {
        return signInTime;
    }

    public void setSignInTime(java.time.LocalDateTime signInTime) {
        this.signInTime = signInTime;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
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
    
    public List<String> getRoles() {
        return roles;
    }
    
    public void setRoles(List<String> roles) {
        this.roles = roles;
        this.primaryRole = determinePrimaryRole(roles);
        this.isAdmin = roles != null && roles.contains("ROLE_ADMIN");
        this.isUser = roles != null && roles.contains("ROLE_USER");
        this.message = generateWelcomeMessage(this.username, roles);
    }
    
    public String getPrimaryRole() {
        return primaryRole;
    }
    
    public void setPrimaryRole(String primaryRole) {
        this.primaryRole = primaryRole;
    }
    
    public boolean isAdmin() {
        return isAdmin;
    }
    
    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }
    
    public boolean isUser() {
        return isUser;
    }
    
    public void setUser(boolean user) {
        isUser = user;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    // Helper methods
    private String determinePrimaryRole(List<String> roles) {
        if (roles == null || roles.isEmpty()) {
            return "ROLE_USER";
        }
        if (roles.contains("ROLE_ADMIN")) {
            return "ROLE_ADMIN";
        }
        return roles.get(0);
    }
    
    private String generateWelcomeMessage(String username, List<String> roles) {
        if (roles != null && roles.contains("ROLE_ADMIN")) {
            return "Welcome back, " + username + "! You have admin privileges.";
        } else {
            return "Welcome back, " + username + "! You are logged in as a regular user.";
        }
    }
}
