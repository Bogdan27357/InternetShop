package ru.synergy.db.internetshop.application.query.model;

import java.math.BigDecimal;

public class CartItemView {
    private final String productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public CartItemView(String productId, int quantity, BigDecimal unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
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
