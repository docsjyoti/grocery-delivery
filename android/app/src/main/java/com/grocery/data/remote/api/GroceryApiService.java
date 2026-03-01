package com.grocery.data.remote.api;

import com.grocery.data.remote.dto.*;
import com.grocery.data.model.*;
import io.reactivex.rxjava3.core.Single;
import java.util.List;
import retrofit2.http.*;

/** All backend REST endpoints. */
public interface GroceryApiService {

    // ── Auth ──────────────────────────────────────────────
    @POST("auth/login")
    Single<AuthResponse> login(@Body LoginRequest body);

    @POST("auth/register")
    Single<AuthResponse> register(@Body RegisterRequest body);

    @POST("auth/refresh")
    Single<AuthResponse> refreshToken(@Body RefreshRequest body);

    // ── Products ──────────────────────────────────────────
    @GET("products")
    Single<List<Product>> getProducts(
        @Query("category") String category,
        @Query("page")     int page,
        @Query("size")     int size
    );

    @GET("products/{id}")
    Single<Product> getProduct(@Path("id") long id);

    @GET("products/search")
    Single<List<Product>> searchProducts(@Query("q") String query);

    @GET("products/categories")
    Single<List<String>> getCategories();

    // ── Cart (server-side cart for multi-device sync) ─────
    @GET("cart")
    Single<CartResponse> getCart(@Header("Authorization") String token);

    @POST("cart/items")
    Single<CartResponse> addToCart(@Header("Authorization") String token,
                                   @Body CartItemRequest body);

    @PUT("cart/items/{productId}")
    Single<CartResponse> updateCartItem(@Header("Authorization") String token,
                                        @Path("productId") long productId,
                                        @Body CartItemRequest body);

    @DELETE("cart/items/{productId}")
    Single<CartResponse> removeFromCart(@Header("Authorization") String token,
                                        @Path("productId") long productId);

    // ── Orders ────────────────────────────────────────────
    @POST("orders")
    Single<Order> placeOrder(@Header("Authorization") String token,
                             @Body PlaceOrderRequest body);

    @GET("orders")
    Single<List<Order>> getOrders(@Header("Authorization") String token);

    @GET("orders/{id}")
    Single<Order> getOrder(@Header("Authorization") String token,
                           @Path("id") long id);

    @PUT("orders/{id}/cancel")
    Single<Order> cancelOrder(@Header("Authorization") String token,
                              @Path("id") long id);

    // ── User ──────────────────────────────────────────────
    @GET("users/me")
    Single<User> getProfile(@Header("Authorization") String token);

    @PUT("users/me")
    Single<User> updateProfile(@Header("Authorization") String token,
                               @Body User user);

    // ── Notifications (FCM token upload) ──────────────────
    @POST("notifications/token")
    Single<Void> registerFcmToken(@Header("Authorization") String token,
                                  @Body FcmTokenRequest body);
}
