package ru.synergy.db.internetshop.domain.cart.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

public class ItemQuantityChangedEvent extends BaseDomainEvent {
    private final String productId;
    private final int newQuantity;

    public ItemQuantityChangedEvent(String cartId, String productId, int newQuantity) {
        super(cartId);
        this.productId = productId;
        this.newQuantity = newQuantity;
    }

    @Override
    public String eventType() {
        return "ItemQuantityChanged";
    }

    public String getProductId() {
        return productId;
    }

    public int getNewQuantity() {
        return newQuantity;
    }
}
