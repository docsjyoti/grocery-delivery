package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "order_items")
public class OrderItem {

    @PrimaryKey(autoGenerate = true)
    private Long localId;

    @SerializedName("id")
    private Long id;

    @SerializedName("orderId")
    private Long orderId;

    @SerializedName("productId")
    private Long productId;

    @SerializedName("productName")
    private String productName;

    @SerializedName("productImageUrl")
    private String productImageUrl;

    @SerializedName("quantity")
    private Integer quantity;

    @SerializedName("unitPrice")
    private Double unitPrice;

    @SerializedName("totalPrice")
    private Double totalPrice;

    public OrderItem() {}

    public Long getLocalId()                   { return localId; }
    public void setLocalId(Long localId)       { this.localId = localId; }

    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }

    public Long getOrderId()                   { return orderId; }
    public void setOrderId(Long orderId)       { this.orderId = orderId; }

    public Long getProductId()                 { return productId; }
    public void setProductId(Long productId)   { this.productId = productId; }

    public String getProductName()             { return productName; }
    public void setProductName(String n)       { this.productName = n; }

    public String getProductImageUrl()         { return productImageUrl; }
    public void setProductImageUrl(String u)   { this.productImageUrl = u; }

    public Integer getQuantity()               { return quantity; }
    public void setQuantity(Integer q)         { this.quantity = q; }

    public Double getUnitPrice()               { return unitPrice; }
    public void setUnitPrice(Double p)         { this.unitPrice = p; }

    public Double getTotalPrice()              { return totalPrice; }
    public void setTotalPrice(Double t)        { this.totalPrice = t; }
}
