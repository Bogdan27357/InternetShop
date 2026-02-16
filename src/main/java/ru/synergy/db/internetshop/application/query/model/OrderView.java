package ru.synergy.db.internetshop.application.query.model;

import ru.synergy.db.internetshop.domain.order.OrderItem;
import ru.synergy.db.internetshop.domain.order.OrderStatus;

import java.util.List;

public class OrderView {
    private final String orderId;
    private final String customerId;
    private final OrderStatus status;
    private final List<OrderItem> items;

    public OrderView(String orderId, String customerId, OrderStatus status, List<OrderItem> items) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.status = status;
        this.items = List.copyOf(items);
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
