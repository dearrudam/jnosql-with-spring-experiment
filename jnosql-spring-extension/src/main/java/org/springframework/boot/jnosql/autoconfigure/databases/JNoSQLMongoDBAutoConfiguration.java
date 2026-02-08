package org.springframework.boot.jnosql.autoconfigure.databases;

import jakarta.data.exceptions.MappingException;
import org.eclipse.jnosql.communication.Settings;
import org.eclipse.jnosql.communication.semistructured.DatabaseConfiguration;
import org.eclipse.jnosql.databases.couchbase.communication.CouchbaseDocumentManager;
import org.eclipse.jnosql.databases.mongodb.communication.MongoDBDocumentConfiguration;
import org.eclipse.jnosql.databases.mongodb.communication.MongoDBDocumentManager;
import org.eclipse.jnosql.databases.mongodb.communication.MongoDBDocumentManagerFactory;
import org.eclipse.jnosql.databases.mongodb.mapping.MongoDBTemplate;
import org.eclipse.jnosql.databases.mongodb.mapping.MongoDBTemplateBuilder;
import org.eclipse.jnosql.mapping.Database;
import org.eclipse.jnosql.mapping.DatabaseType;
import org.eclipse.jnosql.mapping.core.Converters;
import org.eclipse.jnosql.mapping.core.config.MappingConfigurations;
import org.eclipse.jnosql.mapping.metadata.EntitiesMetadata;
import org.eclipse.jnosql.mapping.semistructured.EntityConverter;
import org.eclipse.jnosql.mapping.semistructured.EventPersistManager;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.jnosql.autoconfigure.JNoSQLAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;

import java.util.Optional;

import static org.eclipse.jnosql.mapping.core.config.MappingConfigurations.DOCUMENT_DATABASE;
import static org.eclipse.jnosql.mapping.core.config.MappingConfigurations.DOCUMENT_PROVIDER;

@AutoConfiguration
@AutoConfigureAfter(JNoSQLAutoConfiguration.class)
@ConditionalOnClass(MongoDBTemplate.class)
public final class JNoSQLMongoDBAutoConfiguration {

    @Bean
    @Lazy
    MongoDBDocumentConfiguration mongoDBDocumentConfiguration() {
        return new MongoDBDocumentConfiguration();
    }

    @Bean
    @Lazy
    MongoDBDocumentManagerFactory mongoDBDocumentManagerFactory(
            Settings settings,
            MongoDBDocumentConfiguration mongoDBDocumentConfiguration) {
        return mongoDBDocumentConfiguration.apply(settings);
    }

    @Bean
    @Lazy
    @Conditional(JNoSQLMongoDBCondition.class)
    MongoDBDocumentManager mongoDBDocumentManager(
            Settings settings,
            MongoDBDocumentManagerFactory mongoDBDocumentManagerFactory) {
        Optional<String> database = settings.get(DOCUMENT_DATABASE, String.class);
        String db = database.orElseThrow(() -> new MappingException("Please, inform the database filling up the property "
                + DOCUMENT_DATABASE));
        MongoDBDocumentManager apply = mongoDBDocumentManagerFactory.apply(db);
        return apply;
    }


    @Bean
    @Lazy
    @Database(DatabaseType.DOCUMENT)
    @Conditional(JNoSQLMongoDBCondition.class)
    MongoDBTemplate mongoDBTemplate(BeanFactory beanFactory) {
        return MongoDBTemplateBuilder
                .builder()
                .withManager(beanFactory.getBean(MongoDBDocumentManager.class))
                .withEntityConverter(beanFactory.getBean(EntityConverter.class))
                .withEntitiesMetadata(beanFactory.getBean(EntitiesMetadata.class))
                .withConverters(beanFactory.getBean(Converters.class))
                .withEventPersistManager(beanFactory.getBean(EventPersistManager.class))
                .build();
    }

    static class JNoSQLMongoDBCondition implements Condition {

        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            Environment environment = context.getEnvironment();
            Optional<String> documentProvider =
                    Optional.ofNullable(environment.getProperty(DOCUMENT_PROVIDER.get()));
            if (documentProvider.isPresent()) {
                return documentProvider
                        .filter(p -> p.equals(MongoDBDocumentConfiguration.class.getName())).isPresent();
            }
            return true;
        }
    }
}
