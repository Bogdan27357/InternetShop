package ru.synergy.db.internetshop.infrastructure.repository;

import ru.synergy.db.internetshop.domain.product.Product;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;

import java.util.Optional;

public class InMemoryProductRepository {
    private final InMemoryEventStore eventStore;

    public InMemoryProductRepository(InMemoryEventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void save(Product product) {
        eventStore.append(product.getId(), product.getUncommittedEvents());
        product.markChangesCommitted();
    }

    public Optional<Product> findById(String id) {
        var events = eventStore.load(id);
        if (events.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(Product.restore(id, events));
    }
}
