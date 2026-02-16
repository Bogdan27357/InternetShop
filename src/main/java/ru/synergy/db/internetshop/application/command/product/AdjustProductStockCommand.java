package ru.synergy.db.internetshop.application.command.product;

public class AdjustProductStockCommand {
    private final String productId;
    private final int delta;

    public AdjustProductStockCommand(String productId, int delta) {
        this.productId = productId;
        this.delta = delta;
    }

    public String getProductId() {
        return productId;
    }

    public int getDelta() {
        return delta;
    }
}
