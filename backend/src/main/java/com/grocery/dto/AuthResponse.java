package com.grocery.dto;
import com.grocery.model.User;
public class AuthResponse {
    private String accessToken; private String refreshToken; private User user;
    public AuthResponse(String at, String rt, User u) { accessToken=at; refreshToken=rt; user=u; }
    public String getAccessToken() { return accessToken; }
    public String getRefreshToken() { return refreshToken; }
    public User getUser() { return user; }
}
