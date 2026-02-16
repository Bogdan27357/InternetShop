package ru.synergy.db.internetshop.application.query;

import ru.synergy.db.internetshop.application.query.cart.GetCartQuery;
import ru.synergy.db.internetshop.application.query.model.CartView;
import ru.synergy.db.internetshop.application.query.projection.CartProjection;

public class CartQueryHandler {
    private final CartProjection projection;

    public CartQueryHandler(CartProjection projection) {
        this.projection = projection;
    }

    public CartView handle(GetCartQuery query) {
        return projection.findById(query.getCartId())
                .orElseThrow(() -> new IllegalStateException("Cart projection not found: " + query.getCartId()));
    }
}
