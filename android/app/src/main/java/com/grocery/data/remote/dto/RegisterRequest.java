package com.grocery.data.remote.dto;
public class RegisterRequest {
    private String username, email, password, fullName, phone;
    public RegisterRequest(String username, String email, String password, String fullName, String phone) {
        this.username = username; this.email = email; this.password = password;
        this.fullName = fullName; this.phone = phone;
    }
    public String getUsername()  { return username; }
    public String getEmail()     { return email; }
    public String getPassword()  { return password; }
    public String getFullName()  { return fullName; }
    public String getPhone()     { return phone; }
}
