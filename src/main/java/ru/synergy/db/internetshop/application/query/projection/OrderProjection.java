package ru.synergy.db.internetshop.application.query.projection;

import ru.synergy.db.internetshop.application.query.model.OrderView;
import ru.synergy.db.internetshop.domain.common.DomainEvent;
import ru.synergy.db.internetshop.domain.order.OrderStatus;
import ru.synergy.db.internetshop.domain.order.events.OrderPlacedEvent;
import ru.synergy.db.internetshop.domain.order.events.OrderStatusChangedEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class OrderProjection implements Consumer<DomainEvent> {
    private final Map<String, OrderView> orders = new HashMap<>();

    @Override
    public void accept(DomainEvent event) {
        if (event instanceof OrderPlacedEvent placed) {
            orders.put(
                    placed.aggregateId(),
                    new OrderView(placed.aggregateId(), placed.getCustomerId(), OrderStatus.CREATED, placed.getItems())
            );
            return;
        }
        if (event instanceof OrderStatusChangedEvent changed) {
            OrderView current = orders.get(changed.aggregateId());
            if (current != null) {
                orders.put(
                        changed.aggregateId(),
                        new OrderView(current.getOrderId(), current.getCustomerId(), changed.getStatus(), current.getItems())
                );
            }
        }
    }

    public List<OrderView> findByCustomerId(String customerId) {
        ArrayList<OrderView> result = new ArrayList<>();
        for (OrderView orderView : orders.values()) {
            if (orderView.getCustomerId().equals(customerId)) {
                result.add(orderView);
            }
        }
        return result;
    }
}
