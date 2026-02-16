package ru.synergy.db.internetshop.application.query.model;

import java.math.BigDecimal;

public class ProductView {
    private final String productId;
    private final String name;
    private final BigDecimal price;
    private final int stock;

    public ProductView(String productId, String name, BigDecimal price, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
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

    public int getStock() {
        return stock;
    }
}
