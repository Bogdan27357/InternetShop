package ru.synergy.db.internetshop.application.command.cart;

public class ChangeCartItemQuantityCommand {
    private final String cartId;
    private final String productId;
    private final int newQuantity;

    public ChangeCartItemQuantityCommand(String cartId, String productId, int newQuantity) {
        this.cartId = cartId;
        this.productId = productId;
        this.newQuantity = newQuantity;
    }

    public String getCartId() {
        return cartId;
    }

    public String getProductId() {
        return productId;
    }

    public int getNewQuantity() {
        return newQuantity;
    }
}
