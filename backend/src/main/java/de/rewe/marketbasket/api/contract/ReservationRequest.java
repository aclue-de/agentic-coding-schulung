package de.rewe.marketbasket.api.contract;

import java.util.List;

/** Incoming contract to reserve a slot for a cart: the slot and the cart lines (api layer). */
public record ReservationRequest(Long slotId, List<ReservationItem> items) {

    public record ReservationItem(Long productId, int quantity) {
    }
}
