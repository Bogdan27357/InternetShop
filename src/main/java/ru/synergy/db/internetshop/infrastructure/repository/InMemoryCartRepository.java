package ru.synergy.db.internetshop.infrastructure.repository;

import ru.synergy.db.internetshop.domain.cart.Cart;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;

import java.util.Optional;

public class InMemoryCartRepository {
    private final InMemoryEventStore eventStore;

    public InMemoryCartRepository(InMemoryEventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void save(Cart cart) {
        eventStore.append(cart.getId(), cart.getUncommittedEvents());
        cart.markChangesCommitted();
    }

    public Optional<Cart> findById(String id) {
        var events = eventStore.load(id);
        if (events.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(Cart.restore(id, events));
    }
}
