package ru.synergy.db.internetshop.domain.cart;

import ru.synergy.db.internetshop.domain.cart.events.CartClearedEvent;
import ru.synergy.db.internetshop.domain.cart.events.CartCreatedEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemAddedToCartEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemQuantityChangedEvent;
import ru.synergy.db.internetshop.domain.cart.events.ItemRemovedFromCartEvent;
import ru.synergy.db.internetshop.domain.common.DomainEvent;
import ru.synergy.db.internetshop.domain.common.EventSourcedAggregateRoot;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cart extends EventSourcedAggregateRoot {
    private String customerId;
    private final Map<String, CartItem> items = new HashMap<>();

    public Cart(String id, String customerId) {
        super(id);
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer id must not be empty");
        }
        raise(new CartCreatedEvent(id, customerId));
    }

    private Cart(String id) {
        super(id);
    }

    public static Cart restore(String id, List<DomainEvent> history) {
        Cart cart = new Cart(id);
        cart.loadFromHistory(history);
        return cart;
    }

    public void addItem(String productId, int quantity, BigDecimal unitPrice) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (items.containsKey(productId)) {
            throw new IllegalStateException("Product is already in cart. Use quantity update.");
        }
        raise(new ItemAddedToCartEvent(getId(), productId, quantity, unitPrice));
    }

    public void changeItemQuantity(String productId, int newQuantity) {
        if (!items.containsKey(productId)) {
            throw new IllegalStateException("Cannot change quantity for missing product");
        }
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        raise(new ItemQuantityChangedEvent(getId(), productId, newQuantity));
    }

    public void removeItem(String productId) {
        if (!items.containsKey(productId)) {
            throw new IllegalStateException("Cannot remove missing product");
        }
        raise(new ItemRemovedFromCartEvent(getId(), productId));
    }

    public void clear() {
        if (items.isEmpty()) {
            return;
        }
        raise(new CartClearedEvent(getId()));
    }

    @Override
    protected void apply(DomainEvent event) {
        if (event instanceof CartCreatedEvent created) {
            this.customerId = created.getCustomerId();
            return;
        }
        if (event instanceof ItemAddedToCartEvent added) {
            items.put(added.getProductId(), new CartItem(added.getProductId(), added.getQuantity(), added.getUnitPrice()));
            return;
        }
        if (event instanceof ItemQuantityChangedEvent changed) {
            items.get(changed.getProductId()).setQuantity(changed.getNewQuantity());
            return;
        }
        if (event instanceof ItemRemovedFromCartEvent removed) {
            items.remove(removed.getProductId());
            return;
        }
        if (event instanceof CartClearedEvent) {
            items.clear();
        }
    }

    public String getCustomerId() {
        return customerId;
    }

    public Map<String, CartItem> getItems() {
        return Collections.unmodifiableMap(items);
    }
}
