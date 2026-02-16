package ru.synergy.db.internetshop.application.command.product;

import java.math.BigDecimal;

public class UpdateProductPriceCommand {
    private final String productId;
    private final BigDecimal newPrice;

    public UpdateProductPriceCommand(String productId, BigDecimal newPrice) {
        this.productId = productId;
        this.newPrice = newPrice;
    }

    public String getProductId() {
        return productId;
    }

    public BigDecimal getNewPrice() {
        return newPrice;
    }
}
