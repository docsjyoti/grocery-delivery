package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "cart_items",
    foreignKeys = @ForeignKey(entity = Product.class,
        parentColumns = "id", childColumns = "productId",
        onDelete = ForeignKey.CASCADE))
public class CartItem {
    @PrimaryKey(autoGenerate = true) private Long id;
    private Long productId;
    private String productName;
    private String productImageUrl;
    private Double productPrice;
    private Integer quantity;

    public CartItem() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getProductId() { return productId; } public void setProductId(Long p) { productId = p; }
    public String getProductName() { return productName; } public void setProductName(String n) { productName = n; }
    public String getProductImageUrl() { return productImageUrl; } public void setProductImageUrl(String u) { productImageUrl = u; }
    public Double getProductPrice() { return productPrice; } public void setProductPrice(Double p) { productPrice = p; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer q) { quantity = q; }
    public double getSubtotal() { return productPrice * quantity; }
}
