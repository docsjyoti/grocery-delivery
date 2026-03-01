package com.grocery.model;

import jakarta.persistence.*;

@Entity @Table(name = "order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "order_id", nullable = false) private Order order;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "product_id", nullable = false) private Product product;
    @Column(nullable = false) private Integer quantity;
    @Column(nullable = false) private Double unitPrice;
    @Column(nullable = false) private Double subtotal;

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Order getOrder() { return order; } public void setOrder(Order o) { order = o; }
    public Product getProduct() { return product; } public void setProduct(Product p) { product = p; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer q) { quantity = q; }
    public Double getUnitPrice() { return unitPrice; } public void setUnitPrice(Double u) { unitPrice = u; }
    public Double getSubtotal() { return subtotal; } public void setSubtotal(Double s) { subtotal = s; }
}
