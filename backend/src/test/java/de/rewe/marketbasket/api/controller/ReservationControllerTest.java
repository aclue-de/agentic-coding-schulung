package de.rewe.marketbasket.api.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.rewe.marketbasket.api.contract.ReservationReply;
import de.rewe.marketbasket.api.mapper.ReservationContractMapper;
import de.rewe.marketbasket.core.checkout.BelowMinimumOrderException;
import de.rewe.marketbasket.core.model.Reservation;
import de.rewe.marketbasket.core.slot.ReservationService;
import de.rewe.marketbasket.core.slot.SlotFullException;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** Web slice test (@WebMvcTest) for the api layer — creates a reservation and maps a full slot to 409. */
@WebMvcTest(ReservationController.class)
class ReservationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReservationService reservationService;

    @MockBean
    private ReservationContractMapper reservationContractMapper;

    @Test
    void creates_reservation() throws Exception {
        Reservation model = new Reservation(1L, 5L,
                Instant.parse("2026-07-11T08:00:00Z"), Instant.parse("2026-07-11T10:00:00Z"), 4);
        when(reservationService.reserve(eq(5L), anyMap())).thenReturn(model);
        when(reservationContractMapper.toReply(any())).thenReturn(new ReservationReply(1L, 5L,
                Instant.parse("2026-07-11T08:00:00Z"), Instant.parse("2026-07-11T10:00:00Z"), 4));

        mockMvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"slotId\":5,\"items\":[{\"productId\":10,\"quantity\":2}]}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.slotId").value(5))
                .andExpect(jsonPath("$.remainingCapacity").value(4));
    }

    @Test
    void full_slot_returns_409() throws Exception {
        when(reservationService.reserve(eq(5L), anyMap())).thenThrow(new SlotFullException(5L));

        mockMvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"slotId\":5,\"items\":[{\"productId\":10,\"quantity\":2}]}"))
                .andExpect(status().isConflict());
    }

    @Test
    void below_minimum_order_returns_422() throws Exception {
        when(reservationService.reserve(eq(5L), anyMap())).thenThrow(new BelowMinimumOrderException(500, 1000));

        mockMvc.perform(post("/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"slotId\":5,\"items\":[{\"productId\":10,\"quantity\":1}]}"))
                .andExpect(status().isUnprocessableEntity());
    }
}
