package com.fooddelivery.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String title;
    @Column(name = "incurred_on") private LocalDateTime incurredOn;
    @Column(nullable = false, columnDefinition = "TEXT") private String content;
    private LocalDateTime updated;
    @Column(name = "created", nullable = false) private LocalDateTime created;
    @ManyToOne @JoinColumn(name = "recorded_by_id") private User recordedBy;

    public Comment() {
        this.incurredOn = LocalDateTime.now();
        this.created = LocalDateTime.now();
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; } public void setTitle(String title) { this.title = title; }
    public LocalDateTime getIncurredOn() { return incurredOn; } public void setIncurredOn(LocalDateTime incurredOn) { this.incurredOn = incurredOn; }
    public String getContent() { return content; } public void setContent(String content) { this.content = content; }
    public LocalDateTime getUpdated() { return updated; } public void setUpdated(LocalDateTime updated) { this.updated = updated; }
    public LocalDateTime getCreated() { return created; } public void setCreated(LocalDateTime created) { this.created = created; }
    public User getRecordedBy() { return recordedBy; } public void setRecordedBy(User recordedBy) { this.recordedBy = recordedBy; }
}
