package com.desenvolvimento.backend.model;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "product")
@Data
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column( nullable = false, length = 100)
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must between character 2 and 100")
    private String name;

    @Column(nullable = false, length = 255)
    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description must not execeed 255 characters")
    public String description;

    @Column(nullable = false)
    @Positive(message = "Value must be positive")
    private double value;

    @Column(nullable = false)
    @PositiveOrZero(message = "Quantity must be zero or greater")
    private int quantity;

    public Product(){

    }
    
    
}
