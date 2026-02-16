package ru.synergy.db.internetshop.application.query;

import ru.synergy.db.internetshop.application.query.model.OrderView;
import ru.synergy.db.internetshop.application.query.order.GetOrdersByCustomerQuery;
import ru.synergy.db.internetshop.application.query.projection.OrderProjection;

import java.util.List;

public class OrderQueryHandler {
    private final OrderProjection projection;

    public OrderQueryHandler(OrderProjection projection) {
        this.projection = projection;
    }

    public List<OrderView> handle(GetOrdersByCustomerQuery query) {
        return projection.findByCustomerId(query.getCustomerId());
    }
}
