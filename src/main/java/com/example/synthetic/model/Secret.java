package com.example.synthetic.model;


import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

/**
 * Represents a stored secret (credentials or tokens)
 * used for authentication in HTTP request steps.
 */
@Entity
@Table(name = "secrets")
public class Secret {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name; // Friendly name for reference

    @Column(nullable = false)
    private String type;
    // BASIC_AUTH, BEARER_TOKEN, API_KEY, OAUTH2_CLIENT

    @Lob
    @Column(nullable = false)
    private String valueEncrypted;
    // Encrypted value (later handled by service layer)

    @Column
    private String metadata;
    // Optional: rotation hints, expiry date, etc.

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column
    private Instant updatedAt;

    // --- Constructors ---
    public Secret() {}

    public Secret(String name, String type, String valueEncrypted) {
        this.name = name;
        this.type = type;
        this.valueEncrypted = valueEncrypted;
    }

    // --- Getters and Setters ---
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValueEncrypted() {
        return valueEncrypted;
    }

    public void setValueEncrypted(String valueEncrypted) {
        this.valueEncrypted = valueEncrypted;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}

