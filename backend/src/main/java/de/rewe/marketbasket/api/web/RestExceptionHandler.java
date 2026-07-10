package de.rewe.marketbasket.api.web;

import de.rewe.marketbasket.core.checkout.BelowMinimumOrderException;
import de.rewe.marketbasket.core.slot.SlotFullException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Maps domain exceptions to HTTP status codes for all controllers (api layer). */
@RestControllerAdvice
public class RestExceptionHandler {

    /** A fully booked slot conflicts with the current server state. */
    @ExceptionHandler(SlotFullException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String slotFull(SlotFullException exception) {
        return exception.getMessage();
    }

    /** The cart total is below the minimum order value — well-formed but not processable. */
    @ExceptionHandler(BelowMinimumOrderException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public String belowMinimum(BelowMinimumOrderException exception) {
        return exception.getMessage();
    }

    /** Unknown slot or product referenced in the request. */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String badRequest(IllegalArgumentException exception) {
        return exception.getMessage();
    }
}
