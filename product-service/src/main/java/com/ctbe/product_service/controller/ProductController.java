package com.ctbe.product_service.controller;

import com.ctbe.product_service.dto.request.CreateProductRequest;
import com.ctbe.product_service.dto.response.ProductDTO;
import com.ctbe.product_service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@Tag(name = "Products", description = "Product catalogue endpoints")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/v1/products?page=0&size=10&sort=name,asc
    @GetMapping
    @Operation(summary = "List all products (paginated)")
    public ResponseEntity<Page<ProductDTO>> list(
            @PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(productService.findAll(pageable));
    }

    // GET /api/v1/products/{id}
    @GetMapping("/{id}")
    @Operation(summary = "Get a product by ID")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.findById(id));
    }

    // GET /api/v1/products/slug/{slug}
    @GetMapping("/slug/{slug}")
    @Operation(summary = "Get a product by slug")
    public ResponseEntity<ProductDTO> getBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(productService.findBySlug(slug));
    }

    // GET /api/v1/products/search?keyword=laptop&maxPrice=500
    @GetMapping("/search")
    @Operation(summary = "Search products by keyword and optional max price")
    public ResponseEntity<List<ProductDTO>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) BigDecimal maxPrice) {
        return ResponseEntity.ok(productService.search(keyword, maxPrice));
    }

    // POST /api/v1/products
    @PostMapping
    @Operation(summary = "Create a new product")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO create(@Valid @RequestBody CreateProductRequest req) {
        return productService.create(req);
    }

    // DELETE /api/v1/products/{id} - soft delete
    @DeleteMapping("/{id}")
    @Operation(summary = "Soft delete a product")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}