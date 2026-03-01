package com.grocery.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity @Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "delivery_person_id")
    private User deliveryPerson;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status = Status.PENDING;

    @Column(nullable = false) private Double totalAmount;
    private String deliveryAddress;
    private Double deliveryLatitude;
    private Double deliveryLongitude;
    private String estimatedDeliveryTime;
    private String paymentMethod;
    @Enumerated(EnumType.STRING) private PaymentStatus paymentStatus = PaymentStatus.PENDING;
    private String stripePaymentIntentId;
    private String notes;

    @Column(updatable = false) private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public enum Status { PENDING, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED }
    public enum PaymentStatus { PENDING, PAID, FAILED, REFUNDED }

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public User getCustomer() { return customer; } public void setCustomer(User c) { customer = c; }
    public User getDeliveryPerson() { return deliveryPerson; } public void setDeliveryPerson(User d) { deliveryPerson = d; }
    public List<OrderItem> getItems() { return items; } public void setItems(List<OrderItem> i) { items = i; }
    public Status getStatus() { return status; } public void setStatus(Status s) { status = s; }
    public Double getTotalAmount() { return totalAmount; } public void setTotalAmount(Double t) { totalAmount = t; }
    public String getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(String a) { deliveryAddress = a; }
    public Double getDeliveryLatitude() { return deliveryLatitude; } public void setDeliveryLatitude(Double l) { deliveryLatitude = l; }
    public Double getDeliveryLongitude() { return deliveryLongitude; } public void setDeliveryLongitude(Double l) { deliveryLongitude = l; }
    public String getEstimatedDeliveryTime() { return estimatedDeliveryTime; } public void setEstimatedDeliveryTime(String e) { estimatedDeliveryTime = e; }
    public String getPaymentMethod() { return paymentMethod; } public void setPaymentMethod(String p) { paymentMethod = p; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(PaymentStatus p) { paymentStatus = p; }
    public String getStripePaymentIntentId() { return stripePaymentIntentId; } public void setStripePaymentIntentId(String s) { stripePaymentIntentId = s; }
    public String getNotes() { return notes; } public void setNotes(String n) { notes = n; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime u) { updatedAt = u; }
}
