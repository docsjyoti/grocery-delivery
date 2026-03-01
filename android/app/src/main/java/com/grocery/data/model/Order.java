package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "orders")
public class Order {
    @PrimaryKey @SerializedName("id")          private Long id;
    @SerializedName("customerId")              private Long customerId;
    @SerializedName("deliveryPersonId")        private Long deliveryPersonId;
    @SerializedName("status")                  private String status;
    // PENDING | CONFIRMED | PREPARING | OUT_FOR_DELIVERY | DELIVERED | CANCELLED
    @SerializedName("totalAmount")             private Double totalAmount;
    @SerializedName("deliveryAddress")         private String deliveryAddress;
    @SerializedName("deliveryLatitude")        private Double deliveryLatitude;
    @SerializedName("deliveryLongitude")       private Double deliveryLongitude;
    @SerializedName("estimatedDeliveryTime")   private String estimatedDeliveryTime;
    @SerializedName("paymentMethod")           private String paymentMethod;
    @SerializedName("paymentStatus")           private String paymentStatus;
    @SerializedName("createdAt")               private String createdAt;
    @SerializedName("notes")                   private String notes;

    public Order() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getCustomerId() { return customerId; } public void setCustomerId(Long c) { customerId = c; }
    public Long getDeliveryPersonId() { return deliveryPersonId; } public void setDeliveryPersonId(Long d) { deliveryPersonId = d; }
    public String getStatus() { return status; } public void setStatus(String s) { status = s; }
    public Double getTotalAmount() { return totalAmount; } public void setTotalAmount(Double t) { totalAmount = t; }
    public String getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(String a) { deliveryAddress = a; }
    public Double getDeliveryLatitude() { return deliveryLatitude; } public void setDeliveryLatitude(Double l) { deliveryLatitude = l; }
    public Double getDeliveryLongitude() { return deliveryLongitude; } public void setDeliveryLongitude(Double l) { deliveryLongitude = l; }
    public String getEstimatedDeliveryTime() { return estimatedDeliveryTime; } public void setEstimatedDeliveryTime(String e) { estimatedDeliveryTime = e; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String p) { paymentMethod = p; }
    public String getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(String p) { paymentStatus = p; }
    public String getCreatedAt() { return createdAt; } public void setCreatedAt(String c) { createdAt = c; }
    public String getNotes() { return notes; } public void setNotes(String n) { notes = n; }
}
