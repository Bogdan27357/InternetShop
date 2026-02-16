package ru.synergy.db.internetshop.infrastructure.repository;

import ru.synergy.db.internetshop.domain.order.Order;
import ru.synergy.db.internetshop.infrastructure.events.InMemoryEventStore;

import java.util.Optional;

public class InMemoryOrderRepository {
    private final InMemoryEventStore eventStore;

    public InMemoryOrderRepository(InMemoryEventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void save(Order order) {
        eventStore.append(order.getId(), order.getUncommittedEvents());
        order.markChangesCommitted();
    }

    public Optional<Order> findById(String id) {
        var events = eventStore.load(id);
        if (events.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(Order.restore(id, events));
    }
}
