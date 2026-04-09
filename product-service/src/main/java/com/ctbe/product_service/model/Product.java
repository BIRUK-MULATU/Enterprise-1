package com.ctbe.product_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    @Column(nullable = false)
    private double price;

    @Min(value = 0, message = "Stock quantity cannot be negative")
    private int stockQty;

    @NotBlank(message = "Category is required")
    private String category;

    // Empty constructor - required by JPA
    public Product() {}

    // Constructor with all fields
    public Product(String name, double price,
                   int stockQty, String category) {
        this.name = name;
        this.price = price;
        this.stockQty = stockQty;
        this.category = category;
    }

    // Getters
    public Long getId()        { return id; }
    public String getName()    { return name; }
    public double getPrice()   { return price; }
    public int getStockQty()   { return stockQty; }
    public String getCategory(){ return category; }

    // Setters
    public void setId(Long id)         { this.id = id; }
    public void setName(String n)      { this.name = n; }
    public void setPrice(double p)     { this.price = p; }
    public void setStockQty(int q)     { this.stockQty = q; }
    public void setCategory(String c)  { this.category = c; }
}