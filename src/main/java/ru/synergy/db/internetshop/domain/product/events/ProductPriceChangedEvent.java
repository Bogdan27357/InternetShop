package ru.synergy.db.internetshop.domain.product.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

import java.math.BigDecimal;

public class ProductPriceChangedEvent extends BaseDomainEvent {
    private final BigDecimal newPrice;

    public ProductPriceChangedEvent(String productId, BigDecimal newPrice) {
        super(productId);
        this.newPrice = newPrice;
    }

    @Override
    public String eventType() {
        return "ProductPriceChanged";
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }
}
