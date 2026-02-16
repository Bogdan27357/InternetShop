package ru.synergy.db.internetshop.application.command.product;

import java.math.BigDecimal;

public class CreateProductCommand {
    private final String productId;
    private final String name;
    private final BigDecimal price;
    private final int initialStock;

    public CreateProductCommand(String productId, String name, BigDecimal price, int initialStock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.initialStock = initialStock;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getInitialStock() {
        return initialStock;
    }
}
