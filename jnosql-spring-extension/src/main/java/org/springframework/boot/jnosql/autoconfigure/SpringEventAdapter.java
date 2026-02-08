package org.springframework.boot.jnosql.autoconfigure;

import jakarta.enterprise.event.Event;
import jakarta.enterprise.event.NotificationOptions;
import jakarta.enterprise.util.TypeLiteral;
import org.springframework.context.ApplicationEventPublisher;

import java.lang.annotation.Annotation;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class SpringEventAdapter<T> implements Event<T> {

    private final ApplicationEventPublisher eventPublisher;

    public static <X>SpringEventAdapter<X> of(ApplicationEventPublisher eventPublisher) {
        return new SpringEventAdapter<X>(eventPublisher);
    }

    public SpringEventAdapter(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public void fire(T t) {
        this.eventPublisher.publishEvent(t);
    }

    @Override
    public Event<T> select(Annotation... annotations) {
        return this;
    }

    @Override
    public <U extends T> Event<U> select(Class<U> aClass, Annotation... annotations) {
        return new SpringEventAdapter<U>(eventPublisher);
    }

    @Override
    public <U extends T> Event<U> select(TypeLiteral<U> typeLiteral, Annotation... annotations) {
        return new SpringEventAdapter<U>(eventPublisher);
    }

    @Override
    public <U extends T> CompletionStage<U> fireAsync(U u, NotificationOptions notificationOptions) {
        return CompletableFuture
                .runAsync(() -> this.eventPublisher.publishEvent(u), notificationOptions.getExecutor())
                .thenApply(v -> u);
    }

    @Override
    public <U extends T> CompletionStage<U> fireAsync(U u) {
        return CompletableFuture
                .runAsync(() -> this.eventPublisher.publishEvent(u))
                .thenApply(v -> u);
    }
}
