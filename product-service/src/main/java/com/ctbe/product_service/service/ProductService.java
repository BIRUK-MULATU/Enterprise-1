package com.ctbe.product_service.service;

import com.ctbe.product_service.dto.request.CreateProductRequest;
import com.ctbe.product_service.dto.response.ProductDTO;
import com.ctbe.product_service.exception.ResourceNotFoundException;
import com.ctbe.product_service.mapper.ProductMapper;
import com.ctbe.product_service.model.Category;
import com.ctbe.product_service.model.Product;
import com.ctbe.product_service.repository.CategoryRepository;
import com.ctbe.product_service.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final ProductMapper mapper;

    public ProductService(ProductRepository productRepo,
                          CategoryRepository categoryRepo,
                          ProductMapper mapper) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.mapper = mapper;
    }

    // Create new product
    public ProductDTO create(CreateProductRequest req) {
        Category cat = categoryRepo.findById(req.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found: " + req.categoryId()));

        Product p = new Product();
        p.setName(req.name());
        p.setDescription(req.description());
        p.setPrice(req.price());
        p.setStock(req.stock());
        p.setSlug(slugify(req.name()));
        p.setCategory(cat);

        return mapper.toDTO(productRepo.save(p));
    }

    // Get all products paginated
    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable) {
        return productRepo.findAllWithCategory(pageable)
                .map(mapper::toDTO);
    }

    // Get one product by ID
    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        return productRepo.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + id));
    }

    // Get one product by slug
    @Transactional(readOnly = true)
    public ProductDTO findBySlug(String slug) {
        return productRepo.findBySlug(slug)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + slug));
    }

    // Search by keyword and optional max price
    @Transactional(readOnly = true)
    public List<ProductDTO> search(String keyword, BigDecimal maxPrice) {
        List<Product> results = (keyword != null && !keyword.isBlank())
                ? productRepo.searchByKeyword(keyword)
                : productRepo.findAll();

        return results.stream()
                .filter(p -> maxPrice == null ||
                        p.getPrice().compareTo(maxPrice) <= 0)
                .map(mapper::toDTO)
                .toList();
    }

    // Soft delete
    public void delete(Long id) {
        Product p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + id));
        productRepo.delete(p);
    }

    // Helper - convert name to URL-friendly slug
    private String slugify(String name) {
        return name.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}