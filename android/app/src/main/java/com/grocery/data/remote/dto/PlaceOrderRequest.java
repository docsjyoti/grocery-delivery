package com.grocery.data.remote.dto;
public class PlaceOrderRequest {
    private String deliveryAddress, paymentMethod, notes;
    private Double deliveryLatitude, deliveryLongitude;
    public PlaceOrderRequest(String address, String paymentMethod, String notes, Double lat, Double lng) {
        this.deliveryAddress = address; this.paymentMethod = paymentMethod; this.notes = notes;
        this.deliveryLatitude = lat; this.deliveryLongitude = lng;
    }
    public String getDeliveryAddress()  { return deliveryAddress; }
    public String getPaymentMethod()    { return paymentMethod; }
    public String getNotes()            { return notes; }
    public Double getDeliveryLatitude() { return deliveryLatitude; }
    public Double getDeliveryLongitude(){ return deliveryLongitude; }
}
