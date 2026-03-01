package com.grocery.data.remote.dto;
public class CartItemRequest {
    private Long productId; private Integer quantity;
    public CartItemRequest(Long productId, Integer quantity) { this.productId = productId; this.quantity = quantity; }
    public Long getProductId() { return productId; }
    public Integer getQuantity() { return quantity; }
}
