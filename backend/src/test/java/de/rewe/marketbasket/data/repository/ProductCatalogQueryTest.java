package de.rewe.marketbasket.data.repository;

import static de.rewe.marketbasket.data.repository.ProductSpecifications.hasAllTags;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.hasCategory;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.hasOffer;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.hasVatRate;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.nameContains;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.priceAtLeast;
import static de.rewe.marketbasket.data.repository.ProductSpecifications.priceAtMost;
import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.data.entity.OfferEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import jakarta.persistence.EntityManagerFactory;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.context.TestPropertySource;

/** Data-slice test for the catalog query: filter specifications, safe search, stable sort, N+1-free offers. */
@DataJpaTest
@TestPropertySource(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
class ProductCatalogQueryTest {

    @Autowired
    private ProductRepository repository;

    @Autowired
    private TestEntityManager testEntityManager;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void filters_by_category() {
        repository.save(product("Brot", 200, "Backwaren", 7));
        repository.save(product("Cola", 300, "Getränke", 19));

        List<ProductEntity> result = repository.findAll(hasCategory("Getränke"));

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Cola");
    }

    @Test
    void filters_by_all_tags_with_and_semantics() {
        repository.save(product("Bio-Cola", 300, "Getränke", 19, "bio", "vegan"));
        repository.save(product("Bio-Brot", 200, "Backwaren", 7, "bio"));

        List<ProductEntity> result = repository.findAll(hasAllTags(List.of("bio", "vegan")));

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Bio-Cola");
    }

    @Test
    void filters_by_price_range_inclusive() {
        repository.save(product("Günstig", 100, "X", 7));
        repository.save(product("Mittel", 300, "X", 7));
        repository.save(product("Teuer", 900, "X", 7));

        List<ProductEntity> result = repository.findAll(priceAtLeast(300).and(priceAtMost(300)));

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Mittel");
    }

    @Test
    void filters_by_vat_rate() {
        repository.save(product("Brot", 200, "Backwaren", 7));
        repository.save(product("Cola", 300, "Getränke", 19));

        List<ProductEntity> result = repository.findAll(hasVatRate(19));

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Cola");
    }

    @Test
    void filters_products_that_have_an_offer() {
        repository.save(withOffer(product("Angebot", 300, "X", 7)));
        repository.save(product("Normal", 200, "X", 7));

        List<ProductEntity> result = repository.findAll(hasOffer());

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Angebot");
    }

    @Test
    void searches_name_case_insensitive_substring() {
        repository.save(product("Bio-Vollkornbrot", 200, "Backwaren", 7));
        repository.save(product("Cola", 300, "Getränke", 19));

        List<ProductEntity> result = repository.findAll(nameContains("vollkorn"));

        assertThat(result).extracting(ProductEntity::getName).containsExactly("Bio-Vollkornbrot");
    }

    @Test
    void search_treats_input_as_literal_not_sql() {
        repository.save(product("Cola", 300, "Getränke", 19));

        // A classic injection payload must be matched as a literal substring (parameterized), not executed.
        List<ProductEntity> result = repository.findAll(nameContains("' OR '1'='1"));

        assertThat(result).isEmpty();
    }

    @Test
    void sorts_by_price_then_id_deterministically() {
        // same price -> the order is only defined by the id tie-breaker
        ProductEntity a = repository.save(product("A", 200, "X", 7));
        ProductEntity b = repository.save(product("B", 200, "X", 7));
        ProductEntity c = repository.save(product("C", 200, "X", 7));

        Sort sort = Sort.by("priceCents").ascending().and(Sort.by("id").ascending());
        List<ProductEntity> result = repository.findAll(Specification.where(null), sort);

        assertThat(result).extracting(ProductEntity::getId).containsExactly(a.getId(), b.getId(), c.getId());
    }

    @Test
    void sorts_umlauts_in_german_order() {
        repository.save(product("Zwiebeln", 100, "X", 7));
        repository.save(product("Äpfel", 100, "X", 7));
        repository.save(product("Baguette", 100, "X", 7));

        List<ProductEntity> result =
                repository.findAll(Specification.where(null), Sort.by("nameSort").ascending());

        // ä sorts with a (DIN 5007-1) — not after z as a raw codepoint sort would place it.
        assertThat(result).extracting(ProductEntity::getName).containsExactly("Äpfel", "Baguette", "Zwiebeln");
    }

    @Test
    void loads_offers_without_n_plus_1() {
        for (int i = 0; i < 10; i++) {
            repository.save(withOffer(product("P" + i, 200, "X", 7)));
        }
        testEntityManager.flush();
        testEntityManager.clear(); // detach everything so the query really hits the DB

        Statistics stats = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
        stats.clear();

        Page<ProductEntity> page = repository.findAll(Specification.where(null), PageRequest.of(0, 10));
        page.getContent().forEach(p -> p.getOffers().size()); // touch each product's offers

        // count + select + ONE batched offer load — not one query per product (that would exceed 10)
        assertThat(stats.getPrepareStatementCount()).isLessThanOrEqualTo(4);
    }

    private static ProductEntity product(String name, long priceCents, String category, int vatRatePercent,
                                         String... tags) {
        ProductEntity p = new ProductEntity();
        p.setName(name);
        p.setPriceCents(priceCents);
        p.setCategory(category);
        p.setVatRatePercent(vatRatePercent);
        p.setTags(new ArrayList<>(List.of(tags)));
        return p;
    }

    private static ProductEntity withOffer(ProductEntity product) {
        OfferEntity offer = new OfferEntity();
        offer.setDescription("Aktion");
        offer.setDiscountPercent(10);
        offer.setProduct(product);
        product.getOffers().add(offer);
        return product;
    }
}
