package com.auction.com.auction.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "user_information")
public class UserInformation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @NotBlank
    @Size(max = 100)
    @Column(name = "first_name")
    private String firstName;
    
    @NotBlank
    @Size(max = 100)
    @Column(name = "last_name")
    private String lastName;
    
    @Size(max = 20)
    @Pattern(regexp = "^[+]?[0-9\\s\\-()]{10,20}$", message = "Invalid phone number format")
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @Size(max = 500)
    @Column(name = "address")
    private String address;
    
    @Size(max = 100)
    @Column(name = "city")
    private String city;
    
    @Size(max = 100)
    @Column(name = "state")
    private String state;
    
    @Size(max = 20)
    @Pattern(regexp = "^[0-9]{5,10}$", message = "Invalid postal code format")
    @Column(name = "postal_code")
    private String postalCode;
    
    @Size(max = 100)
    @Column(name = "country")
    private String country;
    
    @Size(max = 1000)
    @Column(name = "bio")
    private String bio;

    
    @Column(name = "points", nullable = false)
    private int points = 0;
    
    @Size(max = 200)
    @Column(name = "profile_picture_url")
    private String profilePictureUrl;

    // ✅ Using Boolean instead of primitive boolean to avoid null assignment errors
    @Column(name = "status", nullable = false)
    private Boolean status = false;

    

    // Constructors
    public UserInformation() {}
    
    public UserInformation(User user, String firstName, String lastName) {
        this.user = user;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getPostalCode() {
        return postalCode;
    }
    
    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public String getBio() {
        return bio;
    }
    
    public void setBio(String bio) {
        this.bio = bio;
    }
    
    public String getProfilePictureUrl() {
        return profilePictureUrl;
    }
    
    public void setProfilePictureUrl(String profilePictureUrl) {
        this.profilePictureUrl = profilePictureUrl;
    }
    
    // ✅ Safe getter for status
    public boolean isStatus() {
        return Boolean.TRUE.equals(status);
    }
    
    public void setStatus(Boolean status) {
        this.status = status;
    }


        public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

}
