package ru.synergy.db.internetshop.domain.cart.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

public class CartCreatedEvent extends BaseDomainEvent {
    private final String customerId;

    public CartCreatedEvent(String cartId, String customerId) {
        super(cartId);
        this.customerId = customerId;
    }

    @Override
    public String eventType() {
        return "CartCreated";
    }

    public String getCustomerId() {
        return customerId;
    }
}
