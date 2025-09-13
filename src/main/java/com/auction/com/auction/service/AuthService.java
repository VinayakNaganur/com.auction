package com.auction.com.auction.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auction.com.auction.dto.JwtResponse;
import com.auction.com.auction.dto.LoginResponse;
import com.auction.com.auction.dto.SigninRequest;
import com.auction.com.auction.dto.SignupRequest;
import com.auction.com.auction.entity.User;
import com.auction.com.auction.repository.UserRepository;
import com.auction.com.auction.security.UserPrincipal;
import com.auction.com.auction.util.JwtUtil;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    public JwtResponse signup(SignupRequest signupRequest) {
        // Check if username already exists
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            throw new RuntimeException("Error: Username is already taken!");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new RuntimeException("Error: Email is already in use!");
        }
        
        // Create new user
        User user = new User(
                signupRequest.getUsername(),
                signupRequest.getEmail(),
                passwordEncoder.encode(signupRequest.getPassword())
        );

        java.util.Set<String> strRoles = signupRequest.getRoles();
        java.util.Set<User.Role> userRoles = new java.util.HashSet<>();

        if (strRoles == null || strRoles.isEmpty()) {
            userRoles.add(User.Role.ROLE_USER);
        } else {
            strRoles.forEach(role -> {
                switch(role) {
                    case "admin":
                        userRoles.add(User.Role.ROLE_ADMIN);
                        break;
                    case "moderator":
                        userRoles.add(User.Role.ROLE_MODERATOR);
                        break;
                    default:
                        userRoles.add(User.Role.ROLE_USER);
                }
            });
        }
        user.setRoles(userRoles);
        userRepository.save(user);
        
        // Generate JWT token
        String jwt = jwtUtil.generateJwtToken(user.getUsername(), user.getAuthorities());
        
        List<String> roles = user.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
        
        return new JwtResponse(jwt, user.getId(), user.getUsername(), user.getEmail(), roles);
    }
    
    public LoginResponse signin(SigninRequest signinRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        signinRequest.getUsernameOrEmail(),
                        signinRequest.getPassword()
                )
        );
        
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String jwt = jwtUtil.generateJwtToken(authentication);
        
        List<String> roles = userPrincipal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
        
        return new LoginResponse(jwt, userPrincipal.getId(), userPrincipal.getUsername(), userPrincipal.getEmail(), roles, java.time.LocalDateTime.now());
    }
    
    public JwtResponse signinLegacy(SigninRequest signinRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        signinRequest.getUsernameOrEmail(),
                        signinRequest.getPassword()
                )
        );
        
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String jwt = jwtUtil.generateJwtToken(authentication);
        
        List<String> roles = userPrincipal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
        
        return new JwtResponse(jwt, userPrincipal.getId(), userPrincipal.getUsername(), userPrincipal.getEmail(), roles);
    }
}
