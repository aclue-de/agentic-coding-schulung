package de.rewe.marketbasket.api.contract;

import java.time.Instant;

/** Outgoing contract of a pickup slot (api layer): window, capacity and remaining free places. */
public record SlotReply(
        Long id,
        Instant startsAt,
        Instant endsAt,
        int capacity,
        int remainingCapacity
) implements BaseReply {
}
