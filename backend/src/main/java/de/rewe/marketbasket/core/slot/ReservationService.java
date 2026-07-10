package de.rewe.marketbasket.core.slot;

import de.rewe.marketbasket.core.checkout.BelowMinimumOrderException;
import de.rewe.marketbasket.core.checkout.PriceCalculator;
import de.rewe.marketbasket.core.model.Reservation;
import de.rewe.marketbasket.data.entity.CartEntity;
import de.rewe.marketbasket.data.entity.CartLineEntity;
import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.entity.ReservationEntity;
import de.rewe.marketbasket.data.repository.CartRepository;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ProductRepository;
import de.rewe.marketbasket.data.repository.ReservationRepository;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Reserves a pickup slot for a cart. Enforces the minimum order value (inclusive boundary) before
 * touching the slot, then checks capacity under a pessimistic write lock so two concurrent requests
 * cannot overbook a slot.
 */
@Service
public class ReservationService {

    private final PickupSlotRepository pickupSlotRepository;
    private final ReservationRepository reservationRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final PriceCalculator priceCalculator;
    private final long minimumOrderCents;

    public ReservationService(PickupSlotRepository pickupSlotRepository,
                              ReservationRepository reservationRepository,
                              CartRepository cartRepository,
                              ProductRepository productRepository,
                              PriceCalculator priceCalculator,
                              @Value("${marketbasket.min-order-cents:1000}") long minimumOrderCents) {
        this.pickupSlotRepository = pickupSlotRepository;
        this.reservationRepository = reservationRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.priceCalculator = priceCalculator;
        this.minimumOrderCents = minimumOrderCents;
    }

    /** Persists the cart and reserves the slot; rejects orders below the minimum or a full slot. */
    @Transactional
    public Reservation reserve(long slotId, Map<Long, Integer> quantitiesByProductId) {
        CartEntity cart = buildCart(quantitiesByProductId);

        long totalCents = priceCalculator.calculateTotalCents(cart);
        if (totalCents < minimumOrderCents) {
            throw new BelowMinimumOrderException(totalCents, minimumOrderCents);
        }

        PickupSlotEntity slot = pickupSlotRepository.findByIdForUpdate(slotId)
                .orElseThrow(() -> new IllegalArgumentException("Unknown slot: " + slotId));

        long reserved = reservationRepository.countByPickupSlot_Id(slotId);
        if (reserved >= slot.getCapacity()) {
            throw new SlotFullException(slotId);
        }

        cartRepository.save(cart);

        ReservationEntity reservation = new ReservationEntity();
        reservation.setPickupSlot(slot);
        reservation.setCart(cart);
        reservationRepository.save(reservation);

        int remaining = slot.getCapacity() - (int) (reserved + 1);
        return new Reservation(reservation.getId(), slot.getId(), slot.getStartsAt(), slot.getEndsAt(), remaining);
    }

    private CartEntity buildCart(Map<Long, Integer> quantitiesByProductId) {
        CartEntity cart = new CartEntity();
        quantitiesByProductId.forEach((productId, quantity) -> {
            ProductEntity product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Unknown product: " + productId));
            CartLineEntity line = new CartLineEntity();
            line.setCart(cart);
            line.setProduct(product);
            line.setQuantity(quantity);
            cart.getLines().add(line);
        });
        return cart;
    }
}
