package com.auction.com.auction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.auction.com.auction.dto.UserInformationRequest;
import com.auction.com.auction.dto.UserInformationResponse;
import com.auction.com.auction.entity.User;
import com.auction.com.auction.entity.UserInformation;
import com.auction.com.auction.repository.UserInformationRepository;
import com.auction.com.auction.repository.UserRepository;
import com.auction.com.auction.security.UserPrincipal;

@Service
@Transactional
public class UserInformationService {
    
    @Autowired
    private UserInformationRepository userInformationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public UserInformationResponse createUserInformation(UserInformationRequest request) {
        User currentUser = getCurrentUser();
        
        // Check if user information already exists
        if (userInformationRepository.existsByUser(currentUser)) {
            throw new RuntimeException("User information already exists. Use update instead.");
        }
        
        UserInformation userInformation = new UserInformation();
        userInformation.setUser(currentUser);
        userInformation.setFirstName(request.getFirstName());
        userInformation.setLastName(request.getLastName());
        userInformation.setPhoneNumber(request.getPhoneNumber());
        userInformation.setAddress(request.getAddress());
        userInformation.setCity(request.getCity());
        userInformation.setState(request.getState());
        userInformation.setPostalCode(request.getPostalCode());
        userInformation.setCountry(request.getCountry());
        userInformation.setBio(request.getBio());
        userInformation.setProfilePictureUrl(request.getProfilePictureUrl());
        
        UserInformation savedUserInformation = userInformationRepository.save(userInformation);
        return convertToResponse(savedUserInformation);
    }
    
    public UserInformationResponse getUserInformation() {
        User currentUser = getCurrentUser();
        UserInformation userInformation = userInformationRepository.findByUser(currentUser)
                .orElseThrow(() -> new RuntimeException("User information not found"));
        
        return convertToResponse(userInformation);
    }
    
    public UserInformationResponse updateUserInformation(UserInformationRequest request) {
        User currentUser = getCurrentUser();
        UserInformation userInformation = userInformationRepository.findByUser(currentUser)
                .orElseThrow(() -> new RuntimeException("User information not found"));
        
        // Update fields
        userInformation.setFirstName(request.getFirstName());
        userInformation.setLastName(request.getLastName());
        userInformation.setPhoneNumber(request.getPhoneNumber());
        userInformation.setAddress(request.getAddress());
        userInformation.setCity(request.getCity());
        userInformation.setState(request.getState());
        userInformation.setPostalCode(request.getPostalCode());
        userInformation.setCountry(request.getCountry());
        userInformation.setBio(request.getBio());
        userInformation.setProfilePictureUrl(request.getProfilePictureUrl());
        
        UserInformation updatedUserInformation = userInformationRepository.save(userInformation);
        return convertToResponse(updatedUserInformation);
    }
    
    public void deleteUserInformation() {
        User currentUser = getCurrentUser();
        UserInformation userInformation = userInformationRepository.findByUser(currentUser)
                .orElseThrow(() -> new RuntimeException("User information not found"));
        
        userInformationRepository.delete(userInformation);
    }
    
    public boolean hasUserInformation() {
        User currentUser = getCurrentUser();
        return userInformationRepository.existsByUser(currentUser);
    }
    
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal)) {
            throw new RuntimeException("User not authenticated");
        }
        
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        return userRepository.findById(userPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    private UserInformationResponse convertToResponse(UserInformation userInformation) {
        UserInformationResponse response = new UserInformationResponse();
        response.setId(userInformation.getId());
        response.setFirstName(userInformation.getFirstName());
        response.setLastName(userInformation.getLastName());
        response.setPhoneNumber(userInformation.getPhoneNumber());
        response.setAddress(userInformation.getAddress());
        response.setCity(userInformation.getCity());
        response.setState(userInformation.getState());
        response.setPostalCode(userInformation.getPostalCode());
        response.setCountry(userInformation.getCountry());
        response.setBio(userInformation.getBio());
        response.setProfilePictureUrl(userInformation.getProfilePictureUrl());
        response.setUsername(userInformation.getUser().getUsername());
        response.setEmail(userInformation.getUser().getEmail());
        
        return response;
    }
}
