package com.grocery.data.remote.dto;
public class FcmTokenRequest {
    private String token;
    public FcmTokenRequest(String token) { this.token = token; }
    public String getToken() { return token; }
}
