package com.algoforge.entities;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public class BaseEntity {
    // UUID shared by all entity types as their primary key.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // Time the record was created.
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    // Time of the most recent record update.
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;
}
