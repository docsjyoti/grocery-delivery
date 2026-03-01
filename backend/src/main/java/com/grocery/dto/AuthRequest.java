package com.grocery.dto;
import jakarta.validation.constraints.*;
public class AuthRequest {
    @Email @NotBlank private String email;
    @NotBlank @Size(min=6) private String password;
    public String getEmail() { return email; } public void setEmail(String e) { email = e; }
    public String getPassword() { return password; } public void setPassword(String p) { password = p; }
}
