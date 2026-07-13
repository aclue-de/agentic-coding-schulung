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
 * On local startup (default profile, i.e. not "postgres"), inserts a demo catalogue — a few hundred products
 * with tags and offers, spread over the usual grocery categories — so the end-to-end slice
 * Frontend → Backend → DB is visible right away and pagination/sorting are meaningful. Inactive in real
 * operation (Postgres).
 */
@Configuration
@Profile("!postgres")
public class LocalSeed {

    private static final String[] OFFER_TEXTS = {
        "Wochenangebot", "Nur diese Woche", "Aktion", "Sparpreis", "Menge sparen", "Neu im Sortiment"
    };

    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            List<ProductEntity> catalogue = new ArrayList<>();
            addShowcase(catalogue);
            addBulkCatalogue(catalogue);
            repository.saveAll(catalogue);
        };
    }

    /**
     * Hand-picked items used throughout the demos. The VAT rate is set explicitly per product (not derived
     * from the category): food is usually reduced (7 %), drinks and luxury food (e.g. caviar) are regular (19 %).
     */
    private static void addShowcase(List<ProductEntity> c) {
        // Backwaren
        c.add(product("Bio-Vollkornbrot", 249, "Backwaren", 7, "bio"));
        c.add(product("Baguette", 129, "Backwaren", 7));
        c.add(product("Butter-Croissant", 89, "Backwaren", 7));
        c.add(product("Roggenbrötchen", 39, "Backwaren", 7));

        // Getränke — als Getränk regulär besteuert (19 %)
        c.add(product("Hafermilch", 149, "Getränke", 19, "bio", "vegan"));
        c.add(product("Mineralwasser 6x1L", 399, "Getränke", 19));
        c.add(product("Bio-Apfelsaft 1L", 219, "Getränke", 19, "bio", "vegan"));
        c.add(offer(product("Cola 6x0,33L", 349, "Getränke", 19), "Wochenangebot", 15));

        // Obst
        c.add(product("Bananen (1 kg)", 189, "Obst", 7, "vegan"));
        c.add(product("Äpfel (1 kg)", 249, "Obst", 7, "bio", "vegan"));
        c.add(offer(product("Erdbeeren 500g", 299, "Obst", 7, "vegan"), "Nur diese Woche", 20));
        c.add(product("Bio-Zitronen (Netz)", 199, "Obst", 7, "bio", "vegan"));

        // Gemüse
        c.add(product("Karotten (1 kg)", 129, "Gemüse", 7, "vegan"));
        c.add(product("Bio-Tomaten", 279, "Gemüse", 7, "bio", "vegan"));
        c.add(product("Kartoffeln 2,5 kg", 199, "Gemüse", 7, "vegan"));
        c.add(product("Zwiebeln (1 kg)", 99, "Gemüse", 7, "vegan"));

        // Käse
        c.add(product("Gouda jung", 219, "Käse", 7));
        c.add(offer(product("Bergkäse", 379, "Käse", 7), "Reife-Aktion", 10));
        c.add(product("Mozzarella", 149, "Käse", 7));

        // Kühlregal
        c.add(product("Tofu natur", 199, "Kühlregal", 7, "bio", "vegan"));
        c.add(offer(product("Vegane Bratwurst", 279, "Kühlregal", 7, "vegan"), "Grill-Deal", 25));
        c.add(product("Bio-Joghurt", 89, "Kühlregal", 7, "bio"));
        c.add(product("Butter", 239, "Kühlregal", 7));

        // Süßwaren
        c.add(product("Zartbitterschokolade", 199, "Süßwaren", 7, "vegan"));
        c.add(product("Fruchtgummi", 129, "Süßwaren", 7));

        // Tiefkühl
        c.add(product("Bio-Gemüsemischung TK", 199, "Tiefkühl", 7, "bio", "vegan"));
        c.add(offer(product("Vegane Pizza", 349, "Tiefkühl", 7, "vegan"), "2 kaufen, 1 sparen", 30));

        // Feinkost — Luxus-Lebensmittel: trotz Lebensmittel regulär besteuert (19 %)
        c.add(product("Kaviar (50 g)", 2999, "Feinkost", 19));
    }

    /**
     * A realistic, sizeable catalogue generated from per-category word banks (base product × pack/variant).
     * VAT is set per category (drinks 19 %, food 7 %); variants are ordered small→large so price rises with
     * pack size. {@code bio}/{@code vegan} gate whether a category may carry those tags (only plant-based
     * categories are marked vegan, so no dairy/fish is mislabelled); tag names never contradict the product name.
     */
    private static void addBulkCatalogue(List<ProductEntity> c) {
        bulk(c, "Getränke", 79, 19, true, true,
            new String[] {"Apfelschorle", "Orangensaft", "Traubensaft", "Eistee Zitrone", "Eistee Pfirsich",
                "Mineralwasser still", "Mineralwasser spritzig", "Zitronenlimonade", "Cola", "Malzbier",
                "Multivitaminsaft", "Tomatensaft"},
            new String[] {"0,5L", "1L", "1,5L", "6x1L"});

        bulk(c, "Obst", 129, 7, true, true,
            new String[] {"Birnen", "Weintrauben", "Orangen", "Mandarinen", "Kiwi", "Pflaumen",
                "Nektarinen", "Aprikosen", "Heidelbeeren", "Mango"},
            new String[] {"(Schale)", "(250 g)", "(500 g)", "(1 kg)"});

        bulk(c, "Gemüse", 99, 7, true, true,
            new String[] {"Gurken", "Paprika rot", "Paprika gelb", "Zucchini", "Auberginen", "Brokkoli",
                "Blumenkohl", "Lauch", "Spinat", "Champignons", "Süßkartoffeln", "Rote Bete"},
            new String[] {"(250 g)", "(500 g)", "(750 g)", "(1 kg)"});

        bulk(c, "Backwaren", 89, 7, true, false,
            new String[] {"Bauernbrot", "Dinkelbrot", "Sonnenblumenbrot", "Ciabatta", "Landbrot",
                "Krustenbrot", "Mehrkornbrot", "Zwiebelbaguette", "Toastbrot", "Körnertoast"},
            new String[] {"400 g", "500 g", "750 g", "geschnitten"});

        bulk(c, "Käse", 149, 7, true, false,
            new String[] {"Gouda mittelalt", "Edamer", "Emmentaler", "Butterkäse", "Tilsiter",
                "Gouda alt", "Cheddar", "Parmesan", "Bergkäse würzig"},
            new String[] {"gerieben 150 g", "Scheiben 150 g", "am Stück 200 g", "am Stück 400 g"});

        bulk(c, "Kühlregal", 99, 7, true, false,
            new String[] {"Naturjoghurt", "Fruchtjoghurt Erdbeere", "Skyr", "Speisequark", "Schmand",
                "Crème fraîche", "Frischkäse", "Hüttenkäse", "Vanillepudding", "Sauerrahm", "Mascarpone"},
            new String[] {"150 g", "250 g", "400 g", "500 g"});

        bulk(c, "Süßwaren", 99, 7, false, false,
            new String[] {"Vollmilchschokolade", "Nussschokolade", "Weiße Schokolade", "Fruchtbonbons",
                "Lakritz", "Butterkekse", "Waffelröllchen", "Marzipan", "Nougat", "Gummibärchen"},
            new String[] {"100 g", "200 g", "Tafel", "Beutel"});

        bulk(c, "Tiefkühl", 149, 7, true, false,
            new String[] {"Rahmspinat", "Pommes frites", "Erbsen", "Blattspinat", "Beerenmischung",
                "Fischstäbchen", "Gemüsepfanne", "Kräuterbaguette", "Vanilleeis"},
            new String[] {"TK 400 g", "TK 750 g", "TK 1 kg", "TK Familienpackung"});

        bulk(c, "Konserven", 79, 7, true, false,
            new String[] {"Mais", "Kidneybohnen", "Kichererbsen", "Gehackte Tomaten", "Ananas",
                "Pfirsiche", "Thunfisch", "Erbsen & Möhren", "Sauerkraut", "Linsen"},
            new String[] {"190 g", "425 ml", "800 ml", "3er-Pack"});

        bulk(c, "Grundnahrung", 89, 7, true, true,
            new String[] {"Spaghetti", "Penne", "Fusilli", "Basmatireis", "Langkornreis",
                "Weizenmehl Type 405", "Dinkelmehl", "Haferflocken", "Zucker", "Speisestärke", "Couscous"},
            new String[] {"500 g", "1 kg", "2 kg", "Vorratspack"});

        bulk(c, "Frühstück", 129, 7, true, false,
            new String[] {"Cornflakes", "Schoko-Müsli", "Knuspermüsli", "Blütenhonig",
                "Erdbeermarmelade", "Nuss-Nougat-Creme", "Kaffee gemahlen", "Schwarztee"},
            new String[] {"250 g", "500 g", "Glas", "Nachfüllpack"});

        bulk(c, "Gewürze", 99, 7, false, false,
            new String[] {"Pfeffer schwarz", "Meersalz", "Paprika edelsüß", "Currypulver",
                "Oregano", "Basilikum getrocknet", "Knoblauchgranulat", "Chiliflocken"},
            new String[] {"Streuer", "Mühle", "Nachfüllbeutel"});
    }

    private static void bulk(List<ProductEntity> out, String category, long basePriceCents, int vatRatePercent,
            boolean bio, boolean vegan, String[] bases, String[] variants) {
        int i = 0;
        for (String base : bases) {
            for (int v = 0; v < variants.length; v++) {
                String name = base + " " + variants[v];
                long price = basePriceCents + (base.length() * 7L % 12) * 10 + v * 30L;
                List<String> tags = new ArrayList<>();
                if (bio && i % 3 == 0) {
                    tags.add("bio");
                }
                if (vegan && i % 2 == 1) {
                    tags.add("vegan");
                }
                ProductEntity p = product(name, price, category, vatRatePercent, tags.toArray(new String[0]));
                if (i % 6 == 0) {
                    offer(p, OFFER_TEXTS[i % OFFER_TEXTS.length], 10 + (i % 4) * 5);
                }
                out.add(p);
                i++;
            }
        }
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
