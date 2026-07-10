package de.rewe.marketbasket.data.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.hibernate.annotations.BatchSize;

@Entity
@Table(name = "product")
public class ProductEntity extends BaseEntity {

    private String name;
    // Normalized sort key (lowercase, umlauts folded) so "name" sorts in German order — not by codepoint,
    // where ä/ö/ü would land behind z. Computed on save; see ADR-0005 (Locale/Kollation).
    private String nameSort;
    private long priceCents;
    private String category;
    private int vatRatePercent;

    @ElementCollection
    @CollectionTable(name = "product_tag", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();

    // Batch-load offers so a page of products fetches them in a constant number of queries (no N+1).
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @BatchSize(size = 100)
    private List<OfferEntity> offers = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameSort() {
        return nameSort;
    }

    /** Keeps the German sort key in sync with the name on every insert/update (DIN 5007-1: ä→a, ö→o, ü→u, ß→ss). */
    @PrePersist
    @PreUpdate
    private void computeSortKey() {
        this.nameSort = name == null ? null : name.toLowerCase(Locale.GERMAN)
                .replace("ä", "a").replace("ö", "o").replace("ü", "u").replace("ß", "ss");
    }

    public long getPriceCents() {
        return priceCents;
    }

    public void setPriceCents(long priceCents) {
        this.priceCents = priceCents;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getVatRatePercent() {
        return vatRatePercent;
    }

    public void setVatRatePercent(int vatRatePercent) {
        this.vatRatePercent = vatRatePercent;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<OfferEntity> getOffers() {
        return offers;
    }

    public void setOffers(List<OfferEntity> offers) {
        this.offers = offers;
    }
}
