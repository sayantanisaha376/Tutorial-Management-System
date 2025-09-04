package com.example.dto;
// Package for DTO (Data Transfer Objects) → keeps it separate from entity layer

// Import for validation annotations
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

// Import Lombok annotations to remove boilerplate code
import lombok.*;

// Lombok: generates constructor with all fields
@AllArgsConstructor
// Lombok: generates no-argument constructor
@NoArgsConstructor
// Lombok: generates getters, setters, equals, hashCode, toString
@Data
// Lombok: enables Builder pattern
@Builder
// Lombok: generates toString() method
@ToString
public class TutorialDTO {

    // Unique identifier, matches entity id
    private int id;

    // Validation: title cannot be null/empty
    @NotEmpty
    private String title;

    // Validation: description cannot be null/empty
    @NotEmpty
    private String description;

    // Validation: cannot be null (true/false must be provided)
    @NotNull
    private boolean published;

    // Custom constructor excluding "id" → used when creating new tutorials
    public TutorialDTO(String title, String description, boolean published) {
        this.title = title;
        this.description = description;
        this.published = published;
    }
}

