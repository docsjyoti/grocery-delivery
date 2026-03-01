package com.grocery.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity @Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(nullable = false) private String name;
    @Column(columnDefinition = "TEXT") private String description;
    @DecimalMin("0.0") @Column(nullable = false) private Double price;
    private String unit;          // kg | piece | litre | pack
    private String category;
    private String imageUrl;
    @Min(0) private Integer stock = 0;
    private Boolean isOrganic = false;
    @DecimalMin("0") @DecimalMax("100") private Double discount = 0.0;
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "store_id")
    private Store store;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String n) { name = n; }
    public String getDescription() { return description; } public void setDescription(String d) { description = d; }
    public Double getPrice() { return price; } public void setPrice(Double p) { price = p; }
    public String getUnit() { return unit; } public void setUnit(String u) { unit = u; }
    public String getCategory() { return category; } public void setCategory(String c) { category = c; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String i) { imageUrl = i; }
    public Integer getStock() { return stock; } public void setStock(Integer s) { stock = s; }
    public Boolean getIsOrganic() { return isOrganic; } public void setIsOrganic(Boolean o) { isOrganic = o; }
    public Double getDiscount() { return discount; } public void setDiscount(Double d) { discount = d; }
    public boolean isActive() { return active; } public void setActive(boolean a) { active = a; }
    public Store getStore() { return store; } public void setStore(Store s) { store = s; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime u) { updatedAt = u; }
}
