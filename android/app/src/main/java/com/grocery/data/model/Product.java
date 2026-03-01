package com.grocery.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "products")
public class Product {
    @PrimaryKey @SerializedName("id") private Long id;
    @SerializedName("name")        private String name;
    @SerializedName("description") private String description;
    @SerializedName("price")       private Double price;
    @SerializedName("unit")        private String unit;        // kg, piece, litre
    @SerializedName("category")    private String category;
    @SerializedName("imageUrl")    private String imageUrl;
    @SerializedName("stock")       private Integer stock;
    @SerializedName("isOrganic")   private Boolean isOrganic;
    @SerializedName("discount")    private Double discount;   // percentage 0-100
    @SerializedName("storeId")     private Long storeId;
    @SerializedName("storeName")   private String storeName;

    public Product() {}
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
    public Long getStoreId() { return storeId; } public void setStoreId(Long s) { storeId = s; }
    public String getStoreName() { return storeName; } public void setStoreName(String s) { storeName = s; }

    public double getEffectivePrice() {
        if (discount != null && discount > 0) return price * (1 - discount / 100);
        return price;
    }
}
