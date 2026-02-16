package ru.synergy.db.internetshop.application.command.cart;

import java.math.BigDecimal;

public class AddCartItemCommand {
    private final String cartId;
    private final String productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public AddCartItemCommand(String cartId, String productId, int quantity, BigDecimal unitPrice) {
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getCartId() {
        return cartId;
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
