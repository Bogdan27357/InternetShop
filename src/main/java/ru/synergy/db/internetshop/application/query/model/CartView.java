package ru.synergy.db.internetshop.application.query.model;

import java.util.List;

public class CartView {
    private final String cartId;
    private final String customerId;
    private final List<CartItemView> items;

    public CartView(String cartId, String customerId, List<CartItemView> items) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.items = List.copyOf(items);
    }

    public String getCartId() {
        return cartId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<CartItemView> getItems() {
        return items;
    }
}
