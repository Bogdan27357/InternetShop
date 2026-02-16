package ru.synergy.db.internetshop.domain.product.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

import java.math.BigDecimal;

public class ProductCreatedEvent extends BaseDomainEvent {
    private final String name;
    private final BigDecimal price;
    private final int initialStock;

    public ProductCreatedEvent(String productId, String name, BigDecimal price, int initialStock) {
        super(productId);
        this.name = name;
        this.price = price;
        this.initialStock = initialStock;
    }

    @Override
    public String eventType() {
        return "ProductCreated";
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getInitialStock() {
        return initialStock;
    }
}
