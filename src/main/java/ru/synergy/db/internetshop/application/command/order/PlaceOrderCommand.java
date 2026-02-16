package ru.synergy.db.internetshop.application.command.order;

public class PlaceOrderCommand {
    private final String orderId;
    private final String customerId;
    private final String cartId;

    public PlaceOrderCommand(String orderId, String customerId, String cartId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.cartId = cartId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCartId() {
        return cartId;
    }
}
