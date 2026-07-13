package de.rewe.marketbasket.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Full-stack integration test for POST /reservations: real controller + service + pessimistic-lock
 * repository + H2, NO mocks. Complements the mocked slice/unit tests (lesson from finding F5: a reservation
 * only proves itself end-to-end — lock, capacity and transaction all in play). Test fixtures are persisted
 * explicitly, so the test does not depend on the seed's ordering or ids.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ReservationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PickupSlotRepository slotRepository;

    @Autowired
    private ProductRepository productRepository;

    private long freshSlot(int capacity) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setStartsAt(Instant.parse("2027-01-01T08:00:00Z"));
        slot.setEndsAt(Instant.parse("2027-01-01T10:00:00Z"));
        slot.setCapacity(capacity);
        return slotRepository.save(slot).getId();
    }

    private long product(long priceCents) {
        ProductEntity product = new ProductEntity();
        product.setName("Fixture " + priceCents);
        product.setPriceCents(priceCents);
        product.setVatRatePercent(7);
        return productRepository.save(product).getId();
    }

    private String reservation(long slotId, long productId, int quantity) {
        return "{\"slotId\":" + slotId + ",\"items\":[{\"productId\":" + productId
                + ",\"quantity\":" + quantity + "}]}";
    }

    @Test
    void reserves_a_slot_end_to_end() throws Exception {
        long slotId = freshSlot(1);
        long productId = product(1500); // >= 10 € minimum

        mockMvc.perform(post("/reservations").contentType(MediaType.APPLICATION_JSON)
                        .content(reservation(slotId, productId, 1)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.slotId").value(slotId))
                .andExpect(jsonPath("$.remainingCapacity").value(0));
    }

    @Test
    void full_slot_returns_409() throws Exception {
        long slotId = freshSlot(1);
        String body = reservation(slotId, product(1500), 1);

        mockMvc.perform(post("/reservations").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/reservations").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict());
    }

    @Test
    void below_minimum_order_returns_422() throws Exception {
        long slotId = freshSlot(1);
        long productId = product(500); // 1 × 500 ct < 10 €

        mockMvc.perform(post("/reservations").contentType(MediaType.APPLICATION_JSON)
                        .content(reservation(slotId, productId, 1)))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void unknown_product_returns_400() throws Exception {
        long slotId = freshSlot(1);

        mockMvc.perform(post("/reservations").contentType(MediaType.APPLICATION_JSON)
                        .content(reservation(slotId, 999999, 1)))
                .andExpect(status().isBadRequest());
    }
}
