package ru.synergy.db.internetshop.application.query.projection;

import ru.synergy.db.internetshop.application.query.model.CartItemView;
import ru.synergy.db.internetshop.application.query.model.CartView;
import ru.synergy.db.internetshop.domain.cart.events.CartClearedEvent;
import ru.synergy.db.internetshop.domain.cart.events.CartCreatedEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemAddedToCartEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemQuantityChangedEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemRemovedFromCartEvent;
import ru.synergy.db.internetshop.domain.common.DomainEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

public class CartProjection implements Consumer<DomainEvent> {
    private final Map<String, CartView> carts = new HashMap<>();

    @Override
    public void accept(DomainEvent event) {
        if (event instanceof CartCreatedEvent created) {
            carts.put(created.aggregateId(), new CartView(created.aggregateId(), created.getCustomerId(), new ArrayList<>()));
            return;
        }
        if (event instanceof ItemAddedToCartEvent added) {
            CartView current = carts.get(added.aggregateId());
            if (current == null) {
                return;
            }
            ArrayList<CartItemView> items = new ArrayList<>(current.getItems());
            items.add(new CartItemView(added.getProductId(), added.getQuantity(), added.getUnitPrice()));
            carts.put(current.getCartId(), new CartView(current.getCartId(), current.getCustomerId(), items));
            return;
        }
        if (event instanceof ItemQuantityChangedEvent changed) {
            CartView current = carts.get(changed.aggregateId());
            if (current == null) {
                return;
            }
            ArrayList<CartItemView> items = new ArrayList<>();
            for (CartItemView item : current.getItems()) {
                if (item.getProductId().equals(changed.getProductId())) {
                    items.add(new CartItemView(item.getProductId(), changed.getNewQuantity(), item.getUnitPrice()));
                } else {
                    items.add(item);
                }
            }
            carts.put(current.getCartId(), new CartView(current.getCartId(), current.getCustomerId(), items));
            return;
        }
        if (event instanceof ItemRemovedFromCartEvent removed) {
            CartView current = carts.get(removed.aggregateId());
            if (current == null) {
                return;
            }
            ArrayList<CartItemView> items = new ArrayList<>();
            for (CartItemView item : current.getItems()) {
                if (!item.getProductId().equals(removed.getProductId())) {
                    items.add(item);
                }
            }
            carts.put(current.getCartId(), new CartView(current.getCartId(), current.getCustomerId(), items));
            return;
        }
        if (event instanceof CartClearedEvent cleared) {
            CartView current = carts.get(cleared.aggregateId());
            if (current != null) {
                carts.put(current.getCartId(), new CartView(current.getCartId(), current.getCustomerId(), new ArrayList<>()));
            }
        }
    }

    public Optional<CartView> findById(String cartId) {
        return Optional.ofNullable(carts.get(cartId));
    }
}
