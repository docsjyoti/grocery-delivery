package com.grocery.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "stores")
public class Store {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    private String description;
    private String address;
    private Double latitude;
    private Double longitude;
    private String imageUrl;
    private boolean active = true;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "owner_id") private User owner;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String n) { name = n; }
    public String getDescription() { return description; } public void setDescription(String d) { description = d; }
    public String getAddress() { return address; } public void setAddress(String a) { address = a; }
    public Double getLatitude() { return latitude; } public void setLatitude(Double l) { latitude = l; }
    public Double getLongitude() { return longitude; } public void setLongitude(Double l) { longitude = l; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String i) { imageUrl = i; }
    public boolean isActive() { return active; } public void setActive(boolean a) { active = a; }
    public User getOwner() { return owner; } public void setOwner(User o) { owner = o; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
