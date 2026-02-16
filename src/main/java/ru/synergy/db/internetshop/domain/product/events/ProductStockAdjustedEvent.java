package ru.synergy.db.internetshop.domain.product.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

public class ProductStockAdjustedEvent extends BaseDomainEvent {
    private final int delta;

    public ProductStockAdjustedEvent(String productId, int delta) {
        super(productId);
        this.delta = delta;
    }

    @Override
    public String eventType() {
        return "ProductStockAdjusted";
    }

    public int getDelta() {
        return delta;
    }
}
