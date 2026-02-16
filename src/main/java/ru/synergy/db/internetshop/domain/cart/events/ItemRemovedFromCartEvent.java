package ru.synergy.db.internetshop.domain.cart.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

public class ItemRemovedFromCartEvent extends BaseDomainEvent {
    private final String productId;

    public ItemRemovedFromCartEvent(String cartId, String productId) {
        super(cartId);
        this.productId = productId;
    }

    @Override
    public String eventType() {
        return "ItemRemovedFromCart";
    }

    public String getProductId() {
        return productId;
    }
}
