package com.ctbe.product_service.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ProductRequest {

    // Getters
    @NotBlank(message = "Name is required")
    private String name;

    @DecimalMin(value = "0.01",
            message = "Price must be greater than 0")
    private double price;

    @Min(value = 0,
            message = "Stock quantity cannot be negative")
    private int stockQty;

    @NotBlank(message = "Category is required")
    private String category;

    // Setters
    public void setName(String n)     { this.name = n; }
    public void setPrice(double p)    { this.price = p; }
    public void setStockQty(int q)    { this.stockQty = q; }
    public void setCategory(String c) { this.category = c; }
}