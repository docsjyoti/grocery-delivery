package com.grocery.data.remote.dto;
import com.google.gson.annotations.SerializedName;
import com.grocery.data.model.CartItem;
import java.util.List;
public class CartResponse {
    @SerializedName("items")      private List<CartItem> items;
    @SerializedName("totalPrice") private Double totalPrice;
    public List<CartItem> getItems()  { return items; }
    public Double getTotalPrice()     { return totalPrice; }
}
