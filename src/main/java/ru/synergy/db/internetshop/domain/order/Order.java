package ru.synergy.db.internetshop.domain.order;

import ru.synergy.db.internetshop.domain.common.DomainEvent;
import ru.synergy.db.internetshop.domain.common.EventSourcedAggregateRoot;
import ru.synergy.db.internetshop.domain.order.events.OrderPlacedEvent;
import ru.synergy.db.internetshop.domain.order.events.OrderStatusChangedEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order extends EventSourcedAggregateRoot {
    private String customerId;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;

    public Order(String id, String customerId, List<OrderItem> items) {
        super(id);
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer id must not be empty");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        raise(new OrderPlacedEvent(id, customerId, items));
    }

    private Order(String id) {
        super(id);
    }

    public static Order restore(String id, List<DomainEvent> history) {
        Order order = new Order(id);
        order.loadFromHistory(history);
        return order;
    }

    public void changeStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Order status must not be null");
        }
        if (status == newStatus) {
            return;
        }
        raise(new OrderStatusChangedEvent(getId(), newStatus));
    }

    @Override
    protected void apply(DomainEvent event) {
        if (event instanceof OrderPlacedEvent placed) {
            this.customerId = placed.getCustomerId();
            this.items.clear();
            this.items.addAll(placed.getItems());
            this.status = OrderStatus.CREATED;
            return;
        }
        if (event instanceof OrderStatusChangedEvent changed) {
            this.status = changed.getStatus();
        }
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public OrderStatus getStatus() {
        return status;
    }
}
