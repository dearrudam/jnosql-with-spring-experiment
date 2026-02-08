package org.springframework.boot.jnosql.autoconfigure;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.util.TypeLiteral;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.core.ResolvableType;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.stream.Stream;

public class SpringInstance<T> implements Instance<T> {

    private final BeanFactory beanFactory;
    private final ObjectProvider<T> provider;
    private final Class<T> type;

    public SpringInstance(
            BeanFactory beanFactory,
            ObjectProvider<T> provider,
            Class<T> type) {
        this.beanFactory = beanFactory;
        this.provider = provider;
        this.type = type;
    }

    @Override
    public T get() {
        return provider.getObject();
    }

    @Override
    public Instance<T> select(Annotation... qualifiers) {
        // Spring não suporta seleção dinâmica por anotações
        // Mantém o provider atual
        return this;
    }

    @Override
    public <U extends T> Instance<U> select(Class<U> subtype, Annotation... qualifiers) {
        return new SpringInstance<>(
                this.beanFactory,
                this.beanFactory.getBeanProvider(ResolvableType.forType(subtype)),
                subtype
        );
    }

    @Override
    public <U extends T> Instance<U> select(TypeLiteral<U> typeLiteral, Annotation... annotations) {
        return null;
    }

    @Override
    public boolean isUnsatisfied() {
        return provider.getIfAvailable() == null;
    }

    @Override
    public boolean isAmbiguous() {
        return provider.stream().count() > 1;
    }

    @Override
    public boolean isResolvable() {
        return Instance.super.isResolvable();
    }

    @Override
    public void destroy(T instance) {
        // Spring gerencia ciclo de vida automaticamente
    }

    @Override
    public Handle<T> getHandle() {
        return null;
    }

    @Override
    public Iterable<? extends Handle<T>> handles() {
        return null;
    }

    @Override
    public Stream<? extends Handle<T>> handlesStream() {
        return Instance.super.handlesStream();
    }

    @Override
    public Stream<T> stream() {
        return provider.orderedStream();
    }

    @Override
    public Iterator<T> iterator() {
        return provider.iterator();
    }
}