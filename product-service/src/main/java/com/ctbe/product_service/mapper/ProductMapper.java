package com.ctbe.product_service.mapper;

import com.ctbe.product_service.dto.response.ProductDTO;
import com.ctbe.product_service.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDTO toDTO(Product p) {
        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getSlug(),
                p.getCategory() != null ? p.getCategory().getName() : null,
                p.getCategory() != null ? p.getCategory().getId()   : null,
                p.getCreatedAt()
        );
    }
}