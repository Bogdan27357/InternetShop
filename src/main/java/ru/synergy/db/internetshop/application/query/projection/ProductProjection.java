package ru.synergy.db.internetshop.application.query.projection;

import ru.synergy.db.internetshop.application.query.model.ProductView;
import ru.synergy.db.internetshop.domain.common.DomainEvent;
import ru.synergy.db.internetshop.domain.product.events.ProductCreatedEvent;
import ru.synergy.db.internetshop.domain.product.events.ProductPriceChangedEvent;
import ru.synergy.db.internetshop.domain.product.events.ProductStockAdjustedEvent;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

public class ProductProjection implements Consumer<DomainEvent> {
    private final Map<String, ProductView> products = new HashMap<>();

    @Override
    public void accept(DomainEvent event) {
        if (event instanceof ProductCreatedEvent created) {
            products.put(
                    created.aggregateId(),
                    new ProductView(created.aggregateId(), created.getName(), created.getPrice(), created.getInitialStock())
            );
            return;
        }
        if (event instanceof ProductPriceChangedEvent changed) {
            ProductView current = products.get(changed.aggregateId());
            if (current != null) {
                products.put(
                        changed.aggregateId(),
                        new ProductView(current.getProductId(), current.getName(), changed.getNewPrice(), current.getStock())
                );
            }
            return;
        }
        if (event instanceof ProductStockAdjustedEvent adjusted) {
            ProductView current = products.get(adjusted.aggregateId());
            if (current != null) {
                int newStock = current.getStock() + adjusted.getDelta();
                products.put(
                        adjusted.aggregateId(),
                        new ProductView(current.getProductId(), current.getName(), current.getPrice(), newStock)
                );
            }
        }
    }

    public Optional<ProductView> findById(String productId) {
        return Optional.ofNullable(products.get(productId));
    }

    public BigDecimal totalStockValue(String productId) {
        ProductView view = products.get(productId);
        if (view == null) {
            return BigDecimal.ZERO;
        }
        return view.getPrice().multiply(BigDecimal.valueOf(view.getStock()));
    }
}
