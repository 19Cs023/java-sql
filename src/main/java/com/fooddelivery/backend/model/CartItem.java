package com.fooddelivery.backend.model;
import jakarta.persistence.*;

@Entity
@Table(name = "cart_items")
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne @JoinColumn(name = "product_id") private Product product;
    @Column(nullable = false) private Integer quantity;
    @ManyToOne @JoinColumn(name = "shop_id") private Shop shop;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private OrderStatus status = OrderStatus.NOT_PROCESSED;

    public CartItem() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Product getProduct() { return product; } public void setProduct(Product product) { this.product = product; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Shop getShop() { return shop; } public void setShop(Shop shop) { this.shop = shop; }
    public OrderStatus getStatus() { return status; } public void setStatus(OrderStatus status) { this.status = status; }
}
