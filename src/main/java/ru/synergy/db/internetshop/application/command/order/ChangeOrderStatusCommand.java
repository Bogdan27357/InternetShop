package ru.synergy.db.internetshop.application.command.order;

import ru.synergy.db.internetshop.domain.order.OrderStatus;

public class ChangeOrderStatusCommand {
    private final String orderId;
    private final OrderStatus status;

    public ChangeOrderStatusCommand(String orderId, OrderStatus status) {
        this.orderId = orderId;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }
}
