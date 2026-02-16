package ru.synergy.db.internetshop.application.query;

import ru.synergy.db.internetshop.application.query.model.ProductView;
import ru.synergy.db.internetshop.application.query.product.GetProductQuery;
import ru.synergy.db.internetshop.application.query.projection.ProductProjection;

public class ProductQueryHandler {
    private final ProductProjection projection;

    public ProductQueryHandler(ProductProjection projection) {
        this.projection = projection;
    }

    public ProductView handle(GetProductQuery query) {
        return projection.findById(query.getProductId())
                .orElseThrow(() -> new IllegalStateException("Product projection not found: " + query.getProductId()));
    }
}
