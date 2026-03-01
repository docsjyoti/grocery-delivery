package com.grocery.dto;
import jakarta.validation.constraints.*;
public class CartItemDto {
    @NotNull private Long productId;
    @Min(1) private Integer quantity;
    public Long getProductId() { return productId; } public void setProductId(Long p) { productId = p; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer q) { quantity = q; }
}
