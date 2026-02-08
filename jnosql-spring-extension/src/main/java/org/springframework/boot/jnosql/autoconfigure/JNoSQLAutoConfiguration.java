package org.springframework.boot.jnosql.autoconfigure;

import org.eclipse.jnosql.communication.Settings;
import org.eclipse.jnosql.communication.SettingsBuilder;
import org.eclipse.jnosql.communication.semistructured.IdFieldNameSupplier;
import org.eclipse.jnosql.mapping.core.Converters;
import org.eclipse.jnosql.mapping.metadata.EntitiesMetadata;
import org.eclipse.jnosql.mapping.metadata.GroupEntityMetadata;
import org.eclipse.jnosql.mapping.reflection.ReflectionEntitiesMetadataBuilder;
import org.eclipse.jnosql.mapping.reflection.spi.ReflectionEntityMetadataExtension;
import org.eclipse.jnosql.mapping.reflection.spi.ReflectionGroupEntityMetadataBuilder;
import org.eclipse.jnosql.mapping.semistructured.EntityConverter;
import org.eclipse.jnosql.mapping.semistructured.EntityConverterFactory;
import org.eclipse.jnosql.mapping.semistructured.EventPersistManager;
import org.eclipse.jnosql.mapping.semistructured.ProjectorConverter;
import org.eclipse.jnosql.mapping.semistructured.SpringEntityConverterFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.Environment;

import java.util.List;
import java.util.Optional;

@AutoConfiguration
@ConditionalOnClass(Settings.class)
public final class JNoSQLAutoConfiguration {

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @ConditionalOnMissingBean
    SettingsBuilder settingsBuilder(List<SettingsBuilderCustomizer> customizers) {
        SettingsBuilder builder = Settings.builder();
        customizers.forEach(c -> c.customize(builder));
        return builder;
    }

    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @ConditionalOnMissingBean
    Settings settings(SettingsBuilder builder, Environment environment) {
        loadAllProperties(builder, environment);
        return builder.build();
    }

    private void loadAllProperties(SettingsBuilder builder, Environment env) {
        if (env instanceof ConfigurableEnvironment environment) {
            environment.getPropertySources().forEach(ps -> {
                if (ps instanceof org.springframework.core.env.MapPropertySource mapPropertySource) {
                    mapPropertySource.getSource().forEach((key, value) -> {
                        if (value != null) {
                            builder.put(key, value.toString());
                        }
                    });
                }
            });
        }
    }

    @Bean
    @Lazy
    @ConditionalOnClass(ReflectionEntityMetadataExtension.class)
    GroupEntityMetadata groupEntityMetadata() {
        return ReflectionGroupEntityMetadataBuilder.groupEntityMetadata();
    }

    @Bean
    @Lazy
    @ConditionalOnClass(ReflectionEntityMetadataExtension.class)
    EntitiesMetadata entitiesMetadata(GroupEntityMetadata groupEntityMetadata) {
        return ReflectionEntitiesMetadataBuilder.build(groupEntityMetadata);
    }

    @Bean
    @Lazy
    ProjectorConverter projectorConverter(EntitiesMetadata entitiesMetadata) {
        return new ProjectorConverter(entitiesMetadata);
    }

    @Bean
    @Lazy
    Converters converters(ConfigurableBeanFactory beanFactory) {
        return new SpringConverters(beanFactory);
    }

    @Bean
    @Lazy
    EntityConverterFactory entityConverterFactory(EntitiesMetadata entitiesMetadata, Converters converters,
                                                  ProjectorConverter projectorConverter) {
        return new SpringEntityConverterFactory(entitiesMetadata, converters, projectorConverter);
    }

    @Bean
    @Lazy
    EntityConverter entityConverter(EntityConverterFactory entityConverterFactory,
                                    ConfigurableBeanFactory beanFactory) {
        return entityConverterFactory.create(beanFactory.getBeanProvider(IdFieldNameSupplier.class).getIfAvailable(() -> Optional::empty));
    }

    @Bean
    @Lazy
    EventPersistManager eventPersistManager(ApplicationEventPublisher eventPublisher) {
        return new EventPersistManager(
                SpringEventAdapter.of(eventPublisher),
                SpringEventAdapter.of(eventPublisher)
        );
    }

}
