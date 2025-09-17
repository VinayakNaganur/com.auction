package com.auction.com.auction.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.auction.com.auction.dto.AdminUserInfoResponse;
import com.auction.com.auction.dto.PointsUpdateRequest;
import com.auction.com.auction.dto.StatusUpdateRequest;
import com.auction.com.auction.entity.UserInformation;
import com.auction.com.auction.repository.UserInformationRepository;
import com.auction.com.auction.repository.UserRepository;
import com.auction.com.auction.security.UserPrincipal;

@Service
@Transactional
public class AdminService {
    
    @Autowired
    private UserInformationRepository userInformationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<AdminUserInfoResponse> getAllUserInformation() {
        List<UserInformation> userInfoList = userInformationRepository.findAll();
        
        return userInfoList.stream()
                .map(this::convertToAdminResponse)
                .collect(Collectors.toList());
    }
    
    public AdminUserInfoResponse getUserInformationById(Long id) {
        UserInformation userInformation = userInformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User information not found with id: " + id));
        
        return convertToAdminResponse(userInformation);
    }


    
    public AdminUserInfoResponse updateUserStatus(Long id, StatusUpdateRequest request) {
        UserInformation userInformation = userInformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User information not found with id: " + id));
        
        userInformation.setStatus(request.isStatus());
        UserInformation updatedUserInformation = userInformationRepository.save(userInformation);
        
        return convertToAdminResponse(updatedUserInformation);
    }
    
    public List<AdminUserInfoResponse> getPendingUserInformation() {
        List<UserInformation> pendingUserInfo = userInformationRepository.findAll()
                .stream()
                .filter(userInfo -> !userInfo.isStatus())
                .collect(Collectors.toList());
        
        return pendingUserInfo.stream()
                .map(this::convertToAdminResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public AdminUserInfoResponse addPoints(Long id, PointsUpdateRequest request) {
        UserInformation userInformation = userInformationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User information not found with id: " + id));
        
        int currentPoints = userInformation.getPoints();
        int newPoints = currentPoints + request.getPoints();
        userInformation.setPoints(newPoints);
        
        UserInformation updatedUserInformation = userInformationRepository.save(userInformation);
        
        return convertToAdminResponse(updatedUserInformation);
    }
    
    public List<AdminUserInfoResponse> getApprovedUserInformation() {
        List<UserInformation> approvedUserInfo = userInformationRepository.findAll()
                .stream()
                .filter(UserInformation::isStatus)
                .collect(Collectors.toList());
        
        return approvedUserInfo.stream()
                .map(this::convertToAdminResponse)
                .collect(Collectors.toList());
    }
    
    public long getTotalUsersCount() {
        return userInformationRepository.count();
    }
    
    public long getPendingUsersCount() {
        return userInformationRepository.findAll()
                .stream()
                .filter(userInfo -> !userInfo.isStatus())
                .count();
    }
    
    public long getApprovedUsersCount() {
        return userInformationRepository.findAll()
                .stream()
                .filter(UserInformation::isStatus)
                .count();
    }
    
    private void checkAdminRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal)) {
            throw new RuntimeException("User not authenticated");
        }
        
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        boolean isAdmin = userPrincipal.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
        
        if (!isAdmin) {
            throw new RuntimeException("Access denied. Admin role required.");
        }
    }
    
    private AdminUserInfoResponse convertToAdminResponse(UserInformation userInformation) {
        AdminUserInfoResponse response = new AdminUserInfoResponse();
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
        response.setStatus(userInformation.isStatus());
        response.setUsername(userInformation.getUser().getUsername());
        response.setEmail(userInformation.getUser().getEmail());
        
        // Convert roles to string
        String roles = userInformation.getUser().getRoles().stream()
                .map(role -> role.name())
                .collect(Collectors.joining(", "));
        response.setRoles(roles);
        
        // Set created date (you might want to add a created date field to UserInformation)
        response.setCreatedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return response;
    }
}
