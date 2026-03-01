package com.grocery.data.remote.dto;
import com.google.gson.annotations.SerializedName;
import com.grocery.data.model.User;
public class AuthResponse {
    @SerializedName("accessToken")  private String accessToken;
    @SerializedName("refreshToken") private String refreshToken;
    @SerializedName("user")         private User user;
    public String getAccessToken()  { return accessToken; }
    public String getRefreshToken() { return refreshToken; }
    public User   getUser()         { return user; }
}
