package com.ctbe.product_service.repository;

import com.ctbe.product_service.model.Category;
import com.ctbe.product_service.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import java.math.BigDecimal;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("dev")
class ProductRepositoryTest {

    @Autowired
    TestEntityManager em;

    @Autowired
    ProductRepository productRepo;

    private Category electronics;

    @BeforeEach
    void setUp() {
        electronics = new Category("Electronics", "Gadgets and devices");
        em.persist(electronics);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("999.00"));
        laptop.setStock(10);
        laptop.setSlug("laptop");
        laptop.setCategory(electronics);
        em.persist(laptop);

        Product keyboard = new Product();
        keyboard.setName("Keyboard");
        keyboard.setPrice(new BigDecimal("49.99"));
        keyboard.setStock(25);
        keyboard.setSlug("keyboard");
        keyboard.setCategory(electronics);
        em.persist(keyboard);

        em.flush();
    }

    @Test
    void findAllWithCategory_returnsPageWithCategoryLoaded() {
        Page<Product> page = productRepo
                .findAllWithCategory(Pageable.ofSize(10));

        assertThat(page.getTotalElements()).isEqualTo(2);

        // Category must be loaded (JOIN FETCH worked)
        page.getContent().forEach(p ->
                assertThat(p.getCategory().getName())
                        .isEqualTo("Electronics"));
    }

    @Test
    void searchByKeyword_matchesNameCaseInsensitive() {
        List<Product> results = productRepo.searchByKeyword("lap");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Laptop");
    }

    @Test
    void delete_softDeletes_productNotVisibleAfterDelete() {
        Product laptop = productRepo.findBySlug("laptop").orElseThrow();
        productRepo.delete(laptop);
        em.flush();
        em.clear();

        // @SQLRestriction filters out deleted row
        assertThat(productRepo.findBySlug("laptop")).isEmpty();

        // Only keyboard remains
        assertThat(productRepo.count()).isEqualTo(1);
    }
}