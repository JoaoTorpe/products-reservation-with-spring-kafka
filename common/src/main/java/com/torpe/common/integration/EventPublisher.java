package com.torpe.common.integration;


import com.torpe.common.integration.event.DomainEvent;

public interface EventPublisher<T extends DomainEvent> {
    public void publishEvent(T event);
}
