package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.SlotReply;
import de.rewe.marketbasket.api.mapper.SlotContractMapper;
import de.rewe.marketbasket.core.slot.SlotService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Pickup-slot endpoints: lists upcoming slots with their remaining capacity. */
@RestController
@RequestMapping("/slots")
public class SlotController {

    private final SlotService slotService;
    private final SlotContractMapper slotContractMapper;

    public SlotController(SlotService slotService, SlotContractMapper slotContractMapper) {
        this.slotService = slotService;
        this.slotContractMapper = slotContractMapper;
    }

    @GetMapping
    public List<SlotReply> availableSlots() {
        return slotContractMapper.toReply(slotService.availableSlots());
    }
}
