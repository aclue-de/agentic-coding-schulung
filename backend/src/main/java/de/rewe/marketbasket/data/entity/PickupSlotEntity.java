package de.rewe.marketbasket.data.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.Instant;

/**
 * A pickup time window with a capacity (data layer). The reservation logic (capacity check,
 * concurrency) is built during the training — see issue #1.
 */
@Entity
@Table(name = "pickup_slot")
public class PickupSlotEntity extends BaseEntity {

    private Instant startsAt;
    private Instant endsAt;
    private int capacity;

    public Instant getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(Instant startsAt) {
        this.startsAt = startsAt;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(Instant endsAt) {
        this.endsAt = endsAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
