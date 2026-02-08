package org.springframework.boot.jnosql.autoconfigure.databases;

import jakarta.data.exceptions.MappingException;
import org.eclipse.jnosql.communication.Settings;
import org.eclipse.jnosql.databases.couchbase.communication.CouchbaseDocumentConfiguration;
import org.eclipse.jnosql.databases.couchbase.communication.CouchbaseDocumentManager;
import org.eclipse.jnosql.databases.couchbase.communication.CouchbaseDocumentManagerFactory;
import org.eclipse.jnosql.databases.couchbase.mapping.CouchbaseTemplate;
import org.eclipse.jnosql.databases.couchbase.mapping.CouchbaseTemplateBuilder;
import org.eclipse.jnosql.mapping.Database;
import org.eclipse.jnosql.mapping.DatabaseType;
import org.eclipse.jnosql.mapping.core.Converters;
import org.eclipse.jnosql.mapping.metadata.EntitiesMetadata;
import org.eclipse.jnosql.mapping.semistructured.EntityConverter;
import org.eclipse.jnosql.mapping.semistructured.EventPersistManager;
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
@ConditionalOnClass(CouchbaseTemplate.class)
public class JNoSQLCouchbaseAutoConfiguration {

    @Bean
    @Lazy
    CouchbaseDocumentConfiguration couchbaseDocumentConfiguration() {
        return new CouchbaseDocumentConfiguration();
    }

    @Bean
    @Lazy
    CouchbaseDocumentManagerFactory couchbaseDocumentManagerFactory(
            Settings settings,
            CouchbaseDocumentConfiguration databaseConfiguration) {
        return databaseConfiguration.apply(settings);
    }

    @Bean
    @Lazy
    @Conditional(JNoSQLCouchbaseDocumentCondition.class)
    CouchbaseDocumentManager couchbaseDocumentManager(
            Settings settings,
            CouchbaseDocumentManagerFactory couchbaseDocumentManagerFactory) {
        Optional<String> database = settings.get(DOCUMENT_DATABASE, String.class);
        String db = database.orElseThrow(() -> new MappingException("Please, inform the database filling up the property "
                + DOCUMENT_DATABASE));
        CouchbaseDocumentManager manager = couchbaseDocumentManagerFactory.apply(db);
        return manager;
    }

    @Bean
    @Lazy
    @Database(DatabaseType.DOCUMENT)
    @Conditional(JNoSQLCouchbaseDocumentCondition.class)
    CouchbaseTemplate couchbaseTemplate(BeanFactory beanFactory) {
        return CouchbaseTemplateBuilder.builder()
                .withManager(beanFactory.getBean(CouchbaseDocumentManager.class))
                .withEntityConverter(beanFactory.getBean(EntityConverter.class))
                .withEntitiesMetadata(beanFactory.getBean(EntitiesMetadata.class))
                .withConverters(beanFactory.getBean(Converters.class))
                .withEventPersistManager(beanFactory.getBean(EventPersistManager.class))
                .build();
    }


    static class JNoSQLCouchbaseDocumentCondition implements Condition {

        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            Environment environment = context.getEnvironment();
            Optional<String> documentProvider =
                    Optional.ofNullable(environment.getProperty(DOCUMENT_PROVIDER.get()));
            if (documentProvider.isPresent()) {
                return documentProvider
                        .filter(p -> p.equals(CouchbaseDocumentConfiguration.class.getName())).isPresent();
            }
            return true;
        }
    }
}
