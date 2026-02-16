package ru.synergy.db.internetshop.application.query.product;

public class GetProductQuery {
    private final String productId;

    public GetProductQuery(String productId) {
        this.productId = productId;
    }

    public String getProductId() {
        return productId;
    }
}
