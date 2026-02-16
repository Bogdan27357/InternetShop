package ru.synergy.db.internetshop.infrastructure.events;

import ru.synergy.db.internetshop.domain.common.DomainEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class InMemoryEventStore {
    private final Map<String, List<DomainEvent>> streams = new HashMap<>();
    private final List<Consumer<DomainEvent>> subscribers = new ArrayList<>();

    public void append(String aggregateId, List<DomainEvent> events) {
        if (events.isEmpty()) {
            return;
        }
        streams.computeIfAbsent(aggregateId, ignored -> new ArrayList<>()).addAll(events);
        for (DomainEvent event : events) {
            for (Consumer<DomainEvent> subscriber : subscribers) {
                subscriber.accept(event);
            }
        }
    }

    public List<DomainEvent> load(String aggregateId) {
        return new ArrayList<>(streams.getOrDefault(aggregateId, List.of()));
    }

    public void subscribe(Consumer<DomainEvent> subscriber) {
        subscribers.add(subscriber);
    }
}
