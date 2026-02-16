package ru.synergy.db.internetshop;

import org.junit.jupiter.api.Test;
import ru.synergy.db.internetshop.application.command.ProductCommandHandler;
import ru.synergy.db.internetshop.application.command.product.AdjustProductStockCommand;
import ru.synergy.db.internetshop.application.command.product.CreateProductCommand;
import ru.synergy.db.internetshop.application.command.product.UpdateProductPriceCommand;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;
import ru.synergy.db.internetshop.infrastructure.repository.InMemoryProductRepository;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventSourcingTest {
    @Test
    void aggregateRestoresStateFromEventHistory() {
        InMemoryEventStore eventStore = new InMemoryEventStore();
        InMemoryProductRepository repository = new InMemoryProductRepository(eventStore);
        ProductCommandHandler handler = new ProductCommandHandler(repository);

        handler.handle(new CreateProductCommand("product-1", "Keyboard", BigDecimal.valueOf(2000), 10));
        handler.handle(new UpdateProductPriceCommand("product-1", BigDecimal.valueOf(2500)));
        handler.handle(new AdjustProductStockCommand("product-1", -3));

        var restored = repository.findById("product-1").orElseThrow();
        assertEquals(BigDecimal.valueOf(2500), restored.getPrice());
        assertEquals(7, restored.getStock());
        assertEquals(3, restored.getVersion());
    }
}
