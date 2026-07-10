package de.rewe.marketbasket.data.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Links a cart to a reserved pickup slot (data layer). */
@Entity
@Table(name = "reservation")
public class ReservationEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pickup_slot_id")
    private PickupSlotEntity pickupSlot;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cart_id")
    private CartEntity cart;

    public PickupSlotEntity getPickupSlot() {
        return pickupSlot;
    }

    public void setPickupSlot(PickupSlotEntity pickupSlot) {
        this.pickupSlot = pickupSlot;
    }

    public CartEntity getCart() {
        return cart;
    }

    public void setCart(CartEntity cart) {
        this.cart = cart;
    }
}
