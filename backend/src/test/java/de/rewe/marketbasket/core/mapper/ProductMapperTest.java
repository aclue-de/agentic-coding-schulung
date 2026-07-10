package de.rewe.marketbasket.core.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import de.rewe.marketbasket.core.model.Product;
import de.rewe.marketbasket.data.entity.OfferEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Example unit test (JUnit 5 + AssertJ) — the reference style the agent should learn from:
 * one behaviour per test, a speaking name, arrange/act/assert.
 */
class ProductMapperTest {

    private final ProductMapper mapper = new ProductMapperImpl();

    @Test
    void maps_product_with_offers_to_model() {
        ProductEntity entity = new ProductEntity();
        entity.setName("Bio-Vollkornbrot");
        entity.setPriceCents(249);
        entity.setCategory("Backwaren");
        entity.setVatRatePercent(7);
        entity.setTags(List.of("bio"));
        OfferEntity offer = new OfferEntity();
        offer.setDescription("Wochenangebot");
        offer.setDiscountPercent(20);
        entity.getOffers().add(offer);

        Product model = mapper.toModel(entity);

        assertThat(model.name()).isEqualTo("Bio-Vollkornbrot");
        assertThat(model.priceCents()).isEqualTo(249);
        assertThat(model.category()).isEqualTo("Backwaren");
        assertThat(model.vatRatePercent()).isEqualTo(7);
        assertThat(model.tags()).containsExactly("bio");
        assertThat(model.offers()).hasSize(1);
        assertThat(model.offers().get(0).description()).isEqualTo("Wochenangebot");
        assertThat(model.offers().get(0).discountPercent()).isEqualTo(20);
    }
}
