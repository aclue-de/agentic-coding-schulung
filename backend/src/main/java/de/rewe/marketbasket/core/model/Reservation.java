package de.rewe.marketbasket.core.model;

import java.time.Instant;

/** Reservation domain model (core layer): a confirmed pickup slot for a persisted cart. */
public record Reservation(
        Long id,
        Long slotId,
        Instant startsAt,
        Instant endsAt,
        int remainingCapacity
) implements BaseModel {
}
