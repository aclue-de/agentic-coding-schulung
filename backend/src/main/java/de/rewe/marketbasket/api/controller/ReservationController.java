package de.rewe.marketbasket.api.controller;

import de.rewe.marketbasket.api.contract.ReservationReply;
import de.rewe.marketbasket.api.contract.ReservationRequest;
import de.rewe.marketbasket.api.mapper.ReservationContractMapper;
import de.rewe.marketbasket.core.model.Reservation;
import de.rewe.marketbasket.core.slot.ReservationService;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** Reservation endpoints: reserves a pickup slot for a cart (201 Created), or 409 if the slot is full. */
@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationContractMapper reservationContractMapper;

    public ReservationController(ReservationService reservationService,
                                 ReservationContractMapper reservationContractMapper) {
        this.reservationService = reservationService;
        this.reservationContractMapper = reservationContractMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationReply reserve(@RequestBody ReservationRequest request) {
        Map<Long, Integer> quantities = new LinkedHashMap<>();
        for (ReservationRequest.ReservationItem item : request.items()) {
            quantities.merge(item.productId(), item.quantity(), Integer::sum);
        }
        Reservation reservation = reservationService.reserve(request.slotId(), quantities);
        return reservationContractMapper.toReply(reservation);
    }
}
