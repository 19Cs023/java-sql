package com.fooddelivery.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) @JoinColumn(name = "order_id") private java.util.List<CartItem> products;
    @Column(name = "customer_name", nullable = false) private String customerName;
    @Column(name = "customer_email", nullable = false) private String customerEmail;
    @Embedded private DeliveryAddress deliveryAddress;
    @Column(name = "payment_id") private String paymentId;
    private LocalDateTime updated;
    @Column(name = "created", nullable = false) private LocalDateTime created;
    @ManyToOne @JoinColumn(name = "user_id") private User user;

    public Order() {
        this.created = LocalDateTime.now();
        this.products = new java.util.ArrayList<>();
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public java.util.List<CartItem> getProducts() { return products; } public void setProducts(java.util.List<CartItem> products) { this.products = products; }
    public String getCustomerName() { return customerName; } public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerEmail() { return customerEmail; } public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public DeliveryAddress getDeliveryAddress() { return deliveryAddress; } public void setDeliveryAddress(DeliveryAddress deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public String getPaymentId() { return paymentId; } public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public LocalDateTime getUpdated() { return updated; } public void setUpdated(LocalDateTime updated) { this.updated = updated; }
    public LocalDateTime getCreated() { return created; } public void setCreated(LocalDateTime created) { this.created = created; }
    public User getUser() { return user; } public void setUser(User user) { this.user = user; }
}
