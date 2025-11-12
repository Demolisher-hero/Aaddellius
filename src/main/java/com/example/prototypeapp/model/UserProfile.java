package com.example.prototypeapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // Provides getId(), getName(), etc.
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // <--- The field for which getId() is generated

    private String name;
    private String email;
    private String bio;

    // The Lombok @Data annotation automatically generates:
    // - public Long getId()
    // - public void setId(Long id)
    // - ... and getters/setters for name, email, and bio
}