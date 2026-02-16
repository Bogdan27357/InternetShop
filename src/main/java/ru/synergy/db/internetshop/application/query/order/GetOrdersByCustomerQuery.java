package ru.synergy.db.internetshop.application.query.order;

public class GetOrdersByCustomerQuery {
    private final String customerId;

    public GetOrdersByCustomerQuery(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerId() {
        return customerId;
    }
}
