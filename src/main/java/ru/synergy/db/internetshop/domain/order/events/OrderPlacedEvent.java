package ru.synergy.db.internetshop.domain.order.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;
import ru.synergy.db.internetshop.domain.order.OrderItem;

import java.util.List;

public class OrderPlacedEvent extends BaseDomainEvent {
    private final String customerId;
    private final List<OrderItem> items;

    public OrderPlacedEvent(String orderId, String customerId, List<OrderItem> items) {
        super(orderId);
        this.customerId = customerId;
        this.items = List.copyOf(items);
    }

    @Override
    public String eventType() {
        return "OrderPlaced";
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
