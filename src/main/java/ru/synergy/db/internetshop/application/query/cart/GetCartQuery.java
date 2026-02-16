package ru.synergy.db.internetshop.application.query.cart;

public class GetCartQuery {
    private final String cartId;

    public GetCartQuery(String cartId) {
        this.cartId = cartId;
    }

    public String getCartId() {
        return cartId;
    }
}
