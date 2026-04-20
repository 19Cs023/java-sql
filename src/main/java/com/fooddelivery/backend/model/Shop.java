package com.fooddelivery.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shops")
public class Shop {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String name;
    @Lob @Column(name = "image_data", columnDefinition="MEDIUMBLOB") private byte[] imageData;
    @Column(name = "image_content_type") private String imageContentType;
    private String description;
    private LocalDateTime updated;
    @Column(name = "created", nullable = false) private LocalDateTime created;
    @ManyToOne @JoinColumn(name = "owner_id") private User owner;

    public Shop() { this.created = LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public byte[] getImageData() { return imageData; } public void setImageData(byte[] imageData) { this.imageData = imageData; }
    public String getImageContentType() { return imageContentType; } public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public LocalDateTime getUpdated() { return updated; } public void setUpdated(LocalDateTime updated) { this.updated = updated; }
    public LocalDateTime getCreated() { return created; } public void setCreated(LocalDateTime created) { this.created = created; }
    public User getOwner() { return owner; } public void setOwner(User owner) { this.owner = owner; }
}
