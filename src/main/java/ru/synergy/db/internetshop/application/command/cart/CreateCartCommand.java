package ru.synergy.db.internetshop.application.command.cart;

public class CreateCartCommand {
    private final String cartId;
    private final String customerId;

    public CreateCartCommand(String cartId, String customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
    }

    public String getCartId() {
        return cartId;
    }

    public String getCustomerId() {
        return customerId;
    }
}
