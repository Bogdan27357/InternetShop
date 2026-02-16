package ru.synergy.db.internetshop.domain.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class EventSourcedAggregateRoot {
    private final String id;
    private int version;
    private final List<DomainEvent> uncommittedEvents = new ArrayList<>();

    protected EventSourcedAggregateRoot(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Aggregate id must not be empty");
        }
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public int getVersion() {
        return version;
    }

    public List<DomainEvent> getUncommittedEvents() {
        return Collections.unmodifiableList(uncommittedEvents);
    }

    public void markChangesCommitted() {
        uncommittedEvents.clear();
    }

    protected void raise(DomainEvent event) {
        apply(event);
        uncommittedEvents.add(event);
        version++;
    }

    public void loadFromHistory(List<DomainEvent> history) {
        for (DomainEvent event : history) {
            apply(event);
            version++;
        }
    }

    protected abstract void apply(DomainEvent event);
}
