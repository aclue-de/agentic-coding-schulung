package de.rewe.marketbasket.data;

import de.rewe.marketbasket.data.entity.ProductEntity;
import de.rewe.marketbasket.data.repository.ProductRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * On local startup (default profile, i.e. not "postgres"), inserts a few sample products so the
 * end-to-end slice Frontend → Backend → DB is visible right away. Inactive in real operation (Postgres).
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
            repository.saveAll(List.of(
                    product("Bio-Vollkornbrot", 249, "Backwaren", List.of("bio")),
                    product("Hafermilch", 149, "Getraenke", List.of("bio", "vegan")),
                    product("Bananen (1 kg)", 189, "Obst", List.of("vegan")),
                    product("Gouda jung", 219, "Kaese", List.of()),
                    product("Tofu natur", 199, "Kuehlregal", List.of("bio", "vegan")),
                    product("Mineralwasser 6x1L", 399, "Getraenke", List.of())
            ));
        };
    }

    private static ProductEntity product(String name, long priceCents, String category, List<String> tags) {
        ProductEntity p = new ProductEntity();
        p.setName(name);
        p.setPriceCents(priceCents);
        p.setCategory(category);
        p.setTags(new ArrayList<>(tags));
        return p;
    }
}
