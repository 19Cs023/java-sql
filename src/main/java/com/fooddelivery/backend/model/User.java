package com.fooddelivery.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false, unique = true) private String email;
    @Column(name = "hashed_password", nullable = false) private String hashedPassword;
    private String salt;
    private LocalDateTime updated;
    @Column(name = "is_shop_keeper") private Boolean isShopKeeper = false;
    @Column(name = "stripe_customer") private String stripeCustomer;
    @Column(name = "created", nullable = false) private LocalDateTime created;

    public User() { this.created = LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getHashedPassword() { return hashedPassword; } public void setHashedPassword(String hashedPassword) { this.hashedPassword = hashedPassword; }
    public String getSalt() { return salt; } public void setSalt(String salt) { this.salt = salt; }
    public LocalDateTime getUpdated() { return updated; } public void setUpdated(LocalDateTime updated) { this.updated = updated; }
    public Boolean getIsShopKeeper() { return isShopKeeper; } public void setIsShopKeeper(Boolean isShopKeeper) { this.isShopKeeper = isShopKeeper; }
    public String getStripeCustomer() { return stripeCustomer; } public void setStripeCustomer(String stripeCustomer) { this.stripeCustomer = stripeCustomer; }
    public LocalDateTime getCreated() { return created; } public void setCreated(LocalDateTime created) { this.created = created; }
}
