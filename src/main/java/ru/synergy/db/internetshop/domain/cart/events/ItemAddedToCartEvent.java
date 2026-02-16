package ru.synergy.db.internetshop.domain.cart.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;

import java.math.BigDecimal;

public class ItemAddedToCartEvent extends BaseDomainEvent {
    private final String productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public ItemAddedToCartEvent(String cartId, String productId, int quantity, BigDecimal unitPrice) {
        super(cartId);
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    @Override
    public String eventType() {
        return "ItemAddedToCart";
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
