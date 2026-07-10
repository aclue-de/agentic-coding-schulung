package de.rewe.marketbasket.core.slot;

/** Thrown when a pickup slot has no free capacity left (the api layer maps this to HTTP 409). */
public class SlotFullException extends RuntimeException {

    public SlotFullException(long slotId) {
        super("Pickup slot %d is fully booked.".formatted(slotId));
    }
}
