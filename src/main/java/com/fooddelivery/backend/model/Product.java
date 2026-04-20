package com.fooddelivery.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    @Lob @Column(name = "image_data", columnDefinition="MEDIUMBLOB") private byte[] imageData;
    @Column(name = "image_content_type") private String imageContentType;
    private String description;
    private String category;
    @Column(nullable = false) private Integer quantity;
    @Column(nullable = false) private Double price;
    private LocalDateTime updated;
    @Column(name = "created", nullable = false) private LocalDateTime created;
    @ManyToOne @JoinColumn(name = "shop_id") private Shop shop;

    public Product() { this.created = LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public byte[] getImageData() { return imageData; } public void setImageData(byte[] imageData) { this.imageData = imageData; }
    public String getImageContentType() { return imageContentType; } public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getPrice() { return price; } public void setPrice(Double price) { this.price = price; }
    public LocalDateTime getUpdated() { return updated; } public void setUpdated(LocalDateTime updated) { this.updated = updated; }
    public LocalDateTime getCreated() { return created; } public void setCreated(LocalDateTime created) { this.created = created; }
    public Shop getShop() { return shop; } public void setShop(Shop shop) { this.shop = shop; }
}
