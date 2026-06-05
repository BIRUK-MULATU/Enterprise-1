package com.ctbe.product_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET deleted = TRUE WHERE id = ?")
@SQLRestriction("deleted = FALSE")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    @NotBlank
    @Size(max = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    @Column(nullable = false)
    @NotNull
    @Min(0)
    private Integer stock;

    @Column(unique = true)
    private String slug;

    @Column(nullable = false)
    private boolean deleted = false;

    // OWNING SIDE - holds the FK column category_id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // Constructors
    public Product() {}

    public Product(String name, BigDecimal price,
                   Integer stock, String slug, Category category) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.slug = slug;
        this.category = category;
    }

    // Getters
    public Long getId()               { return id; }
    public String getName()           { return name; }
    public String getDescription()    { return description; }
    public BigDecimal getPrice()      { return price; }
    public Integer getStock()         { return stock; }
    public String getSlug()           { return slug; }
    public boolean isDeleted()        { return deleted; }
    public Category getCategory()     { return category; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    // Setters
    public void setId(Long id)              { this.id = id; }
    public void setName(String n)           { this.name = n; }
    public void setDescription(String d)    { this.description = d; }
    public void setPrice(BigDecimal p)      { this.price = p; }
    public void setStock(Integer s)         { this.stock = s; }
    public void setSlug(String s)           { this.slug = s; }
    public void setDeleted(boolean d)       { this.deleted = d; }
    public void setCategory(Category c)     { this.category = c; }
}