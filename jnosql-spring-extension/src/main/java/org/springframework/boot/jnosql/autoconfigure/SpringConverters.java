package org.springframework.boot.jnosql.autoconfigure;

import jakarta.nosql.AttributeConverter;
import org.eclipse.jnosql.mapping.core.Converters;
import org.eclipse.jnosql.mapping.metadata.FieldParameterMetadata;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;

import java.util.NoSuchElementException;
import java.util.Objects;

public class SpringConverters extends Converters {

    private final ConfigurableBeanFactory beanRegistry;

    public SpringConverters(
            ConfigurableBeanFactory beanRegistry) {
        this.beanRegistry = beanRegistry;
    }

    @Override
    public <X, Y> AttributeConverter<X, Y> get(FieldParameterMetadata metadata) {
        Objects.requireNonNull(metadata, "The metadata is required");
        return instanceOf(metadata);
    }

    @SuppressWarnings("unchecked")
    private <T> T instanceOf(FieldParameterMetadata metadata) {
        Class<T> type = (Class<T>) metadata.converter()
                .orElseThrow(() -> new NoSuchElementException("There is not converter to the field: "
                        + metadata.name() + " in the Field: " + metadata.type()));
        Object t = beanRegistry.getBean(type);

        if (t != null) {
            t = metadata.newConverter()
                    .orElseThrow(() -> new NoSuchElementException("There is not converter to the field: "
                            + metadata.name() + " in the Field: " + metadata.type()));
            beanRegistry.registerSingleton(type.getSimpleName(), t);
        }
        return (T) t;
    }
}
