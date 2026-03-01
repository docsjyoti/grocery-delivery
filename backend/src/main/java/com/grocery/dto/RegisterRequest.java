package com.grocery.dto;
import jakarta.validation.constraints.*;
public class RegisterRequest {
    @NotBlank @Size(min=3,max=50) private String username;
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6) private String password;
    @NotBlank private String fullName;
    private String phone;
    public String getUsername() { return username; } public void setUsername(String u) { username = u; }
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public String getPassword() { return password; } public void setPassword(String p) { password = p; }
    public String getFullName() { return fullName; } public void setFullName(String f) { fullName = f; }
    public String getPhone() { return phone; } public void setPhone(String p) { phone = p; }
}
