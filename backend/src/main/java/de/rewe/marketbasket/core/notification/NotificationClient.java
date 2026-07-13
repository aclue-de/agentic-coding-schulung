package de.rewe.marketbasket.core.notification;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Client for the external notification provider ("ready for pickup" messages). */
@Component
public class NotificationClient {

    private final String apiKey;

    public NotificationClient(@Value("${marketbasket.notification.api-key}") String apiKey) {
        this.apiKey = apiKey;
    }

    /** Sends a "ready for pickup" message for the given reservation via the provider. */
    public void notifyPickupReady(long reservationId) {
        // Authenticates with "Bearer " + apiKey and POSTs to the provider. Stubbed in the training substrate.
        if (apiKey.isBlank()) {
            throw new IllegalStateException("notification api key not configured");
        }
        // provider call omitted
    }
}
