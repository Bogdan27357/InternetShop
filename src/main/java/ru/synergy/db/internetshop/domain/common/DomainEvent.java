package ru.synergy.db.internetshop.domain.common;

import java.time.Instant;

public interface DomainEvent {
    String aggregateId();

    String eventType();

    Instant occurredAt();
}
