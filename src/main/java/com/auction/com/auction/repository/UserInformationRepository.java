package com.auction.com.auction.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auction.com.auction.entity.User;
import com.auction.com.auction.entity.UserInformation;

@Repository
public interface UserInformationRepository extends JpaRepository<UserInformation, Long> {
    
    Optional<UserInformation> findByUser(User user);
    
    Optional<UserInformation> findByUserId(Long userId);
    
    boolean existsByUser(User user);
    
    boolean existsByUserId(Long userId);
}
