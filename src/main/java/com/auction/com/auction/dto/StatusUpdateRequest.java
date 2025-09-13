package com.auction.com.auction.dto;

public class StatusUpdateRequest {
    
    private boolean status;
    
    // Constructors
    public StatusUpdateRequest() {}
    
    public StatusUpdateRequest(boolean status) {
        this.status = status;
    }
    
    // Getters and Setters
    public boolean isStatus() {
        return status;
    }
    
    public void setStatus(boolean status) {
        this.status = status;
    }
}
