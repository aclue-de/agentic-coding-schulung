package de.rewe.marketbasket.core.model;

import java.time.Instant;

/** Pickup slot domain model (core layer): a time window, its capacity and the remaining free places. */
public record PickupSlot(
        Long id,
        Instant startsAt,
        Instant endsAt,
        int capacity,
        int remainingCapacity
) implements BaseModel {
}
