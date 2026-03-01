package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "users")
public class User {
    @PrimaryKey @SerializedName("id") private Long id;
    @SerializedName("username")   private String username;
    @SerializedName("email")      private String email;
    @SerializedName("fullName")   private String fullName;
    @SerializedName("phone")      private String phone;
    @SerializedName("avatarUrl")  private String avatarUrl;
    @SerializedName("role")       private String role; // CUSTOMER | DELIVERY | ADMIN
    @SerializedName("address")    private String address;
    @SerializedName("latitude")   private Double latitude;
    @SerializedName("longitude")  private Double longitude;
    @SerializedName("createdAt")  private String createdAt;

    public User() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; } public void setUsername(String u) { username = u; }
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public String getFullName() { return fullName; } public void setFullName(String n) { fullName = n; }
    public String getPhone() { return phone; } public void setPhone(String p) { phone = p; }
    public String getAvatarUrl() { return avatarUrl; } public void setAvatarUrl(String a) { avatarUrl = a; }
    public String getRole() { return role; } public void setRole(String r) { role = r; }
    public String getAddress() { return address; } public void setAddress(String a) { address = a; }
    public Double getLatitude() { return latitude; } public void setLatitude(Double l) { latitude = l; }
    public Double getLongitude() { return longitude; } public void setLongitude(Double l) { longitude = l; }
    public String getCreatedAt() { return createdAt; } public void setCreatedAt(String c) { createdAt = c; }
}
