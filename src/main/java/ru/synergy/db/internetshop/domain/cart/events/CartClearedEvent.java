package ru.synergy.db.internetshop.domain.cart.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

public class CartClearedEvent extends BaseDomainEvent {
    public CartClearedEvent(String cartId) {
        super(cartId);
    }

    @Override
    public String eventType() {
        return "CartCleared";
    }
}
