package de.rewe.marketbasket.data.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

/** A shopping cart (data layer). Totals are computed by the checkout/price code. */
@Entity
@Table(name = "cart")
public class CartEntity extends BaseEntity {

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartLineEntity> lines = new ArrayList<>();

    public List<CartLineEntity> getLines() {
        return lines;
    }

    public void setLines(List<CartLineEntity> lines) {
        this.lines = lines;
    }
}
