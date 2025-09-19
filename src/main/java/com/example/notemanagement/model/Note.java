package com.example.notemanagement.model;  // Package where the entity lives

import jakarta.persistence.*;              // JPA annotations for ORM mapping
import java.time.LocalDateTime;            // For createdAt & updatedAt timestamps
import java.util.Objects;                  // For equals/hashCode implementation

@Entity                                    // Marks this as a JPA entity (mapped to DB table)
@Table(name = "newusers")                     // Table name in DB is "users"
public class Note {                        // Entity class, still named Note but represents a user

    @Id                                    // Marks as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment primary key
    private Long userId;

    @Column(length = 100, nullable = false) // name cannot be null, max 100 chars
    private String name;

    @Column(length = 100, nullable = false, unique = true) // email must be unique
    private String email;

    @Column(length = 15, nullable = false, unique = true)  // phone must be unique
    private String phone;

    private LocalDateTime createdAt;       // Timestamp when record is created
    private LocalDateTime updatedAt;       // Timestamp when record is last updated

    @Column(length = 100)                  // Who created this record (string, max 100 chars)
    private String createdBy;

    @Column(length = 100)                  // Who last updated this record (string, max 100 chars)
    private String updatedBy;

    // Default constructor (needed by JPA)
    public Note() {}

    // Custom constructor for creating Note objects manually
    public Note(String name, String email, String phone,
                LocalDateTime createdAt, LocalDateTime updatedAt,
                String createdBy, String updatedBy) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
    }

    // ---- Getters and Setters ----
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    // Equals and hashCode (used by Hibernate for object comparison)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;              // Same object reference
        if (!(o instanceof Note)) return false;  // Must be same class
        Note note = (Note) o;
        return Objects.equals(userId, note.userId); // Compare by ID
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);             // Generate hash based on userId
    }

    // Nice readable string for debugging/logging
    @Override
    public String toString() {
        return "Note{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
