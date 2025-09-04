package com.example.entity;
// Package declaration → organizes classes in the project

// Import JPA annotations for entity and database mapping
import jakarta.persistence.*;

// Validation annotation: ensures String is not null or empty
import jakarta.validation.constraints.NotEmpty;

// Validation annotation: ensures field is not null (works for non-String types)
import jakarta.validation.constraints.NotNull;

// Import Lombok annotations to reduce boilerplate code
import lombok.*;

// Generates constructor with all fields
@AllArgsConstructor
// Generates a no-argument constructor (needed by JPA)
@NoArgsConstructor
// Generates getters, setters, equals, hashCode, toString
@Data
// Enables Builder pattern for object creation
@Builder
// Ensures toString() method is generated
@ToString

// Marks this class as a JPA entity → mapped to a table
@Entity
// Maps the entity to the "tutorials" table in DB
@Table(name="tutorials")
public class Tutorial {

    // Primary key of the entity
    @Id
    // Auto-generate primary key values (DB decides strategy)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    // Validation: title must not be null or empty
    @NotEmpty(message = "title cannot be blank")
    // DB column mapping for "title"
    // Not nullable, max length 20, unique values only
    @Column(name = "title", nullable = false, length = 20, unique = true)
    private String title;

    // Validation: description must not be null or empty
    @NotEmpty(message = "Please write a description of the tutorial")
    // DB column mapping for "desc"
    // Not nullable, max length 30, unique values only
    @Column(name = "desc", nullable = false, length = 30, unique = true)
    private String description;

    // Validation: cannot be null (true or false must be provided)
    @NotNull(message = "Published or not ")
    // DB column mapping for publish status
    // Not nullable
    @Column(name="publish status", nullable = false)
    private boolean published;
}
