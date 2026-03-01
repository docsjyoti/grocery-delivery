package com.grocery.data.remote.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

// ── Auth DTOs ─────────────────────────────────────────────────────────────────

class LoginRequest {
    @SerializedName("email")    public String email;
    @SerializedName("password") public String password;
    public LoginRequest(String email, String password) {
        this.email = email; this.password = password;
    }
}

class RegisterRequest {
    @SerializedName("fullName") public String fullName;
    @SerializedName("email")    public String email;
    @SerializedName("phone")    public String phone;
    @SerializedName("password") public String password;
}

class TokenRefreshRequest {
    @SerializedName("refreshToken") public String refreshToken;
    public TokenRefreshRequest(String token) { this.refreshToken = token; }
}

class AuthResponse {
    @SerializedName("accessToken")  public String accessToken;
    @SerializedName("refreshToken") public String refreshToken;
    @SerializedName("user")         public com.grocery.data.model.User user;
}

// ── Order DTOs ────────────────────────────────────────────────────────────────

class PlaceOrderRequest {
    @SerializedName("storeId")        public Long storeId;
    @SerializedName("addressId")      public Long addressId;
    @SerializedName("paymentMethod")  public String paymentMethod;
    @SerializedName("paymentIntentId")public String paymentIntentId;
    @SerializedName("items")          public List<OrderItemRequest> items;
}

class OrderItemRequest {
    @SerializedName("productId") public Long productId;
    @SerializedName("quantity")  public Integer quantity;
    public OrderItemRequest(Long productId, Integer quantity) {
        this.productId = productId; this.quantity = quantity;
    }
}

// ── Payment DTOs ──────────────────────────────────────────────────────────────

class PaymentIntentRequest {
    @SerializedName("amount")   public Long amount;   // in cents
    @SerializedName("currency") public String currency;
    public PaymentIntentRequest(Long amount, String currency) {
        this.amount = amount; this.currency = currency;
    }
}

class PaymentIntentResponse {
    @SerializedName("clientSecret") public String clientSecret;
    @SerializedName("paymentIntentId") public String paymentIntentId;
}

// ── Profile DTOs ──────────────────────────────────────────────────────────────

class UpdateProfileRequest {
    @SerializedName("fullName") public String fullName;
    @SerializedName("phone")    public String phone;
    @SerializedName("avatarUrl")public String avatarUrl;
}

class Address {
    @SerializedName("id")         public Long id;
    @SerializedName("label")      public String label;     // Home | Work | Other
    @SerializedName("line1")      public String line1;
    @SerializedName("line2")      public String line2;
    @SerializedName("city")       public String city;
    @SerializedName("state")      public String state;
    @SerializedName("postalCode") public String postalCode;
    @SerializedName("latitude")   public Double latitude;
    @SerializedName("longitude")  public Double longitude;
    @SerializedName("isDefault")  public Boolean isDefault;
}

// ── Chat DTOs ─────────────────────────────────────────────────────────────────

class ChatRoom {
    @SerializedName("id")              public String id;
    @SerializedName("orderId")         public Long orderId;
    @SerializedName("lastMessage")     public String lastMessage;
    @SerializedName("lastMessageTime") public String lastMessageTime;
    @SerializedName("unreadCount")     public Integer unreadCount;
    @SerializedName("participantName") public String participantName;
    @SerializedName("participantAvatar") public String participantAvatar;
}

// ── Store DTO ─────────────────────────────────────────────────────────────────

class Store {
    @SerializedName("id")        public Long id;
    @SerializedName("name")      public String name;
    @SerializedName("address")   public String address;
    @SerializedName("imageUrl")  public String imageUrl;
    @SerializedName("rating")    public Double rating;
    @SerializedName("minOrder")  public Double minOrder;
    @SerializedName("deliveryFee") public Double deliveryFee;
    @SerializedName("eta")       public Integer eta;         // minutes
    @SerializedName("latitude")  public Double latitude;
    @SerializedName("longitude") public Double longitude;
}
