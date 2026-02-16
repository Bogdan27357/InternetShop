package ru.synergy.db.internetshop.domain.product;

import ru.synergy.db.internetshop.domain.common.DomainEvent;
import ru.synergy.db.internetshop.domain.common.EventSourcedAggregateRoot;
import ru.synergy.db.internetshop.domain.product.events.ProductCreatedEvent;
import ru.synergy.db.internetshop.domain.product.events.ProductPriceChangedEvent;
import ru.synergy.db.internetshop.domain.product.events.ProductStockAdjustedEvent;

import java.math.BigDecimal;
import java.util.List;

public class Product extends EventSourcedAggregateRoot {
    private String name;
    private BigDecimal price;
    private int stock;

    public Product(String id, String name, BigDecimal price, int initialStock) {
        super(id);
        validate(name, price, initialStock);
        raise(new ProductCreatedEvent(id, name, price, initialStock));
    }

    private Product(String id) {
        super(id);
    }

    public static Product restore(String id, List<DomainEvent> history) {
        Product product = new Product(id);
        product.loadFromHistory(history);
        return product;
    }

    public void changePrice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.signum() <= 0) {
            throw new IllegalArgumentException("New price must be positive");
        }
        raise(new ProductPriceChangedEvent(getId(), newPrice));
    }

    public void adjustStock(int delta) {
        if (stock + delta < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        if (delta == 0) {
            return;
        }
        raise(new ProductStockAdjustedEvent(getId(), delta));
    }

    @Override
    protected void apply(DomainEvent event) {
        if (event instanceof ProductCreatedEvent created) {
            this.name = created.getName();
            this.price = created.getPrice();
            this.stock = created.getInitialStock();
            return;
        }
        if (event instanceof ProductPriceChangedEvent changed) {
            this.price = changed.getNewPrice();
            return;
        }
        if (event instanceof ProductStockAdjustedEvent adjusted) {
            this.stock += adjusted.getDelta();
        }
    }

    private static void validate(String name, BigDecimal price, int initialStock) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Product price must be positive");
        }
        if (initialStock < 0) {
            throw new IllegalArgumentException("Initial stock cannot be negative");
        }
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}
