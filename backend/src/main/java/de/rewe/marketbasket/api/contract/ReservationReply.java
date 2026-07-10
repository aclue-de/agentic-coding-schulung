package de.rewe.marketbasket.api.contract;

import java.time.Instant;

/** Outgoing contract of a confirmed reservation (api layer). */
public record ReservationReply(
        Long id,
        Long slotId,
        Instant startsAt,
        Instant endsAt,
        int remainingCapacity
) implements BaseReply {
}
