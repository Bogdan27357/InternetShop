package ru.synergy.db.internetshop.domain.order.events;

import ru.synergy.db.internetshop.domain.common.BaseDomainEvent;
import ru.synergy.db.internetshop.domain.order.OrderStatus;

public class OrderStatusChangedEvent extends BaseDomainEvent {
    private final OrderStatus status;

    public OrderStatusChangedEvent(String orderId, OrderStatus status) {
        super(orderId);
        this.status = status;
    }

    @Override
    public String eventType() {
        return "OrderStatusChanged";
    }

    public OrderStatus getStatus() {
        return status;
    }
}
