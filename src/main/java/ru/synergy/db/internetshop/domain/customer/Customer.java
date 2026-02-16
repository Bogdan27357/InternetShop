package ru.synergy.db.internetshop.domain.customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
    private final String id;
    private final User user;
    private String cartId;
    private final List<String> orderHistory = new ArrayList<>();

    public Customer(String id, User user) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Customer id must not be empty");
        }
        if (user == null) {
            throw new IllegalArgumentException("Customer user must not be null");
        }
        this.id = id;
        this.user = user;
    }

    public void assignCart(String cartId) {
        if (cartId == null || cartId.isBlank()) {
            throw new IllegalArgumentException("Cart id must not be empty");
        }
        this.cartId = cartId;
    }

    public void registerOrder(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order id must not be empty");
        }
        orderHistory.add(orderId);
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getCartId() {
        return cartId;
    }

    public List<String> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }
}
