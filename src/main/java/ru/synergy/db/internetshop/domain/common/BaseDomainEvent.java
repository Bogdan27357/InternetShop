package ru.synergy.db.internetshop.domain.common;

import java.time.Instant;

public abstract class BaseDomainEvent implements DomainEvent {
    private final String aggregateId;
    private final Instant occurredAt;

    protected BaseDomainEvent(String aggregateId) {
        this.aggregateId = aggregateId;
        this.occurredAt = Instant.now();
    }

    @Override
    public String aggregateId() {
        return aggregateId;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }
}
