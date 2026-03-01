package com.grocery.dto;
import jakarta.validation.constraints.NotBlank;
public class PlaceOrderRequest {
    @NotBlank private String deliveryAddress;
    private Double deliveryLatitude; private Double deliveryLongitude;
    @NotBlank private String paymentMethod;
    private String notes;
    public String getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(String a) { deliveryAddress = a; }
    public Double getDeliveryLatitude() { return deliveryLatitude; } public void setDeliveryLatitude(Double l) { deliveryLatitude = l; }
    public Double getDeliveryLongitude() { return deliveryLongitude; } public void setDeliveryLongitude(Double l) { deliveryLongitude = l; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String p) { paymentMethod = p; }
    public String getNotes() { return notes; } public void setNotes(String n) { notes = n; }
}
