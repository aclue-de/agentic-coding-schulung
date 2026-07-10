package de.rewe.marketbasket.data;

import de.rewe.marketbasket.data.entity.OfferEntity;
import de.rewe.marketbasket.data.entity.PickupSlotEntity;
import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.PickupSlotRepository;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * On local startup (default profile, i.e. not "postgres"), inserts a demo catalogue — products with
 * tags and a few offers — so the end-to-end slice Frontend → Backend → DB is visible right away.
 * Inactive in real operation (Postgres).
 */
@Configuration
@Profile("!postgres")
public class LocalSeed {

    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            List<ProductEntity> catalogue = new ArrayList<>();

            // Umsatzsteuersatz je Produkt bei der Anlage gesetzt (nicht aus der Kategorie abgeleitet):
            // Lebensmittel i. d. R. ermäßigt (7 %), Getränke und Luxus-Lebensmittel regulär (19 %).

            // Backwaren
            catalogue.add(product("Bio-Vollkornbrot", 249, "Backwaren", 7, "bio"));
            catalogue.add(product("Baguette", 129, "Backwaren", 7));
            catalogue.add(product("Butter-Croissant", 89, "Backwaren", 7));
            catalogue.add(product("Roggenbrötchen", 39, "Backwaren", 7));

            // Getränke — als Getränk regulär besteuert (19 %)
            catalogue.add(product("Hafermilch", 149, "Getränke", 19, "bio", "vegan"));
            catalogue.add(product("Mineralwasser 6x1L", 399, "Getränke", 19));
            catalogue.add(product("Bio-Apfelsaft 1L", 219, "Getränke", 19, "bio", "vegan"));
            catalogue.add(offer(product("Cola 6x0,33L", 349, "Getränke", 19), "Wochenangebot", 15));

            // Obst
            catalogue.add(product("Bananen (1 kg)", 189, "Obst", 7, "vegan"));
            catalogue.add(product("Äpfel (1 kg)", 249, "Obst", 7, "bio", "vegan"));
            catalogue.add(offer(product("Erdbeeren 500g", 299, "Obst", 7, "vegan"), "Nur diese Woche", 20));
            catalogue.add(product("Bio-Zitronen (Netz)", 199, "Obst", 7, "bio", "vegan"));

            // Gemüse
            catalogue.add(product("Karotten (1 kg)", 129, "Gemüse", 7, "vegan"));
            catalogue.add(product("Bio-Tomaten", 279, "Gemüse", 7, "bio", "vegan"));
            catalogue.add(product("Kartoffeln 2,5 kg", 199, "Gemüse", 7, "vegan"));
            catalogue.add(product("Zwiebeln (1 kg)", 99, "Gemüse", 7, "vegan"));

            // Käse
            catalogue.add(product("Gouda jung", 219, "Käse", 7));
            catalogue.add(offer(product("Bergkäse", 379, "Käse", 7), "Reife-Aktion", 10));
            catalogue.add(product("Mozzarella", 149, "Käse", 7));

            // Kühlregal
            catalogue.add(product("Tofu natur", 199, "Kühlregal", 7, "bio", "vegan"));
            catalogue.add(offer(product("Vegane Bratwurst", 279, "Kühlregal", 7, "vegan"), "Grill-Deal", 25));
            catalogue.add(product("Bio-Joghurt", 89, "Kühlregal", 7, "bio"));
            catalogue.add(product("Butter", 239, "Kühlregal", 7));

            // Süßwaren
            catalogue.add(product("Zartbitterschokolade", 199, "Süßwaren", 7, "vegan"));
            catalogue.add(product("Fruchtgummi", 129, "Süßwaren", 7));

            // Tiefkühl
            catalogue.add(product("Bio-Gemüsemischung TK", 199, "Tiefkühl", 7, "bio", "vegan"));
            catalogue.add(offer(product("Vegane Pizza", 349, "Tiefkühl", 7, "vegan"), "2 kaufen, 1 sparen", 30));

            // Feinkost — Luxus-Lebensmittel: trotz Lebensmittel regulär besteuert (19 %)
            catalogue.add(product("Kaviar (50 g)", 2999, "Feinkost", 19));

            repository.saveAll(catalogue);
        };
    }

    /**
     * Seeds pickup slots for the next few days (three windows per day). Reservations are created via the
     * checkout flow (issue #1), so on a fresh start every slot is fully available.
     */
    @Bean
    CommandLineRunner seedPickupSlots(PickupSlotRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            ZoneId zone = ZoneId.of("Europe/Berlin");
            LocalDate today = LocalDate.now(zone);
            List<PickupSlotEntity> slots = new ArrayList<>();
            for (int day = 1; day <= 3; day++) {
                LocalDate date = today.plusDays(day);
                slots.add(slot(date, 10, 12, 8, zone));
                slots.add(slot(date, 12, 14, 5, zone));
                slots.add(slot(date, 16, 18, 10, zone));
            }
            repository.saveAll(slots);
        };
    }

    private static ProductEntity product(String name, long priceCents, String category, int vatRatePercent,
                                         String... tags) {
        ProductEntity p = new ProductEntity();
        p.setName(name);
        p.setPriceCents(priceCents);
        p.setCategory(category);
        p.setVatRatePercent(vatRatePercent);
        p.setTags(new ArrayList<>(List.of(tags)));
        return p;
    }

    /** Attaches an offer to the product (sets the back-reference) and returns the product. */
    private static ProductEntity offer(ProductEntity product, String description, int discountPercent) {
        OfferEntity o = new OfferEntity();
        o.setDescription(description);
        o.setDiscountPercent(discountPercent);
        o.setProduct(product);
        product.getOffers().add(o);
        return product;
    }

    private static PickupSlotEntity slot(LocalDate date, int fromHour, int toHour, int capacity, ZoneId zone) {
        PickupSlotEntity slot = new PickupSlotEntity();
        slot.setStartsAt(date.atTime(fromHour, 0).atZone(zone).toInstant());
        slot.setEndsAt(date.atTime(toHour, 0).atZone(zone).toInstant());
        slot.setCapacity(capacity);
        return slot;
    }
}
