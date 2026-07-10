package de.rewe.marketbasket.data.repository;

import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.data.entity.ProductEntity;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

/** JPA slice test (@DataJpaTest, embedded H2) for the data layer — persists and reads back an entity. */
@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void saves_and_reads_a_product_with_tags() {
        ProductEntity product = new ProductEntity();
        product.setName("Bio-Vollkornbrot");
        product.setPriceCents(249);
        product.setCategory("Backwaren");
        product.setVatRatePercent(7);
        product.setTags(List.of("bio"));

        productRepository.save(product);

        List<ProductEntity> all = productRepository.findAll();
        assertThat(all).hasSize(1);
        assertThat(all.get(0).getId()).isNotNull();
        assertThat(all.get(0).getName()).isEqualTo("Bio-Vollkornbrot");
        assertThat(all.get(0).getVatRatePercent()).isEqualTo(7);
        assertThat(all.get(0).getTags()).containsExactly("bio");
    }
}
