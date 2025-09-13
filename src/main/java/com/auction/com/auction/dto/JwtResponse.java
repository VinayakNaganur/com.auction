package com.auction.com.auction.dto;

import java.util.List;

public class JwtResponse {
    
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private List<String> roles;
    
    // Constructors
    public JwtResponse() {}
    
    public JwtResponse(String accessToken, Long id, String username, String email, List<String> roles) {
        this.token = accessToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.roles = roles;
    }
    
    // Getters and Setters
    public String getAccessToken() {
        return token;
    }
    
    public void setAccessToken(String accessToken) {
        this.token = accessToken;
    }
    
    public String getTokenType() {
        return type;
    }
    
    public void setTokenType(String tokenType) {
        this.type = tokenType;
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
    }
    
    // Helper methods
    public boolean isAdmin() {
        return roles != null && roles.contains("ROLE_ADMIN");
    }
    
    public boolean isUser() {
        return roles != null && roles.contains("ROLE_USER");
    }
    
    public String getPrimaryRole() {
        if (roles == null || roles.isEmpty()) {
            return "ROLE_USER";
        }
        // Return the highest priority role
        if (roles.contains("ROLE_ADMIN")) {
            return "ROLE_ADMIN";
        }
        return roles.get(0);
    }
}
