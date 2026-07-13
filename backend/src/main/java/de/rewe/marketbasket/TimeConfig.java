package de.rewe.marketbasket;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Application clock. Injecting a {@link Clock} instead of calling {@code Instant.now()} directly keeps
 * time-dependent logic (e.g. which pickup slots count as "upcoming") deterministic and testable — the
 * lesson behind the flaky-test exercise (#4).
 */
@Configuration
public class TimeConfig {

    @Bean
    Clock clock() {
        return Clock.systemDefaultZone();
    }
}
