package de.rewe.marketbasket.api.controller;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.rewe.marketbasket.api.contract.SlotReply;
import de.rewe.marketbasket.api.mapper.SlotContractMapper;
import de.rewe.marketbasket.core.slot.SlotService;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

/** Web slice test (@WebMvcTest) for the api layer — lists slots with their remaining capacity. */
@WebMvcTest(SlotController.class)
class SlotControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SlotService slotService;

    @MockBean
    private SlotContractMapper slotContractMapper;

    @Test
    void lists_slots_with_remaining_capacity() throws Exception {
        when(slotService.availableSlots()).thenReturn(List.of());
        when(slotContractMapper.toReply(anyList())).thenReturn(List.of(
                new SlotReply(1L, Instant.parse("2026-07-11T08:00:00Z"),
                        Instant.parse("2026-07-11T10:00:00Z"), 8, 5)));

        mockMvc.perform(get("/slots"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].capacity").value(8))
                .andExpect(jsonPath("$[0].remainingCapacity").value(5));
    }
}
