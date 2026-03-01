package com.grocery.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(min=3,max=50) @Column(unique = true, nullable = false)
    private String username;

    @Email @NotBlank @Column(unique = true, nullable = false)
    private String email;

    @NotBlank @Column(nullable = false)
    private String password;

    @NotBlank private String fullName;
    private String phone;
    private String avatarUrl;
    private String address;
    private Double latitude;
    private Double longitude;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Role role = Role.CUSTOMER;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();

    private String fcmToken;

    public enum Role { CUSTOMER, DELIVERY, ADMIN }

    // Getters & setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; } public void setUsername(String u) { username = u; }
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public String getPassword() { return password; } public void setPassword(String p) { password = p; }
    public String getFullName() { return fullName; } public void setFullName(String f) { fullName = f; }
    public String getPhone() { return phone; } public void setPhone(String p) { phone = p; }
    public String getAvatarUrl() { return avatarUrl; } public void setAvatarUrl(String a) { avatarUrl = a; }
    public String getAddress() { return address; } public void setAddress(String a) { address = a; }
    public Double getLatitude() { return latitude; } public void setLatitude(Double l) { latitude = l; }
    public Double getLongitude() { return longitude; } public void setLongitude(Double l) { longitude = l; }
    public Role getRole() { return role; } public void setRole(Role r) { role = r; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime u) { updatedAt = u; }
    public String getFcmToken() { return fcmToken; } public void setFcmToken(String f) { fcmToken = f; }
}
