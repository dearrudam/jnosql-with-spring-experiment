package com.example.demo.config;

import com.example.demo.model.Tasks;
import org.eclipse.jnosql.mapping.Database;
import org.eclipse.jnosql.mapping.DatabaseType;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersistenceConfig {

    @Bean
    @ConditionalOnProperty(
            name = "persistence-in-memory",
            havingValue = "true"
    )
    Tasks inMemoryTasks() {
        return new com.example.demo.persistence.inmemory.TasksInMemory();
    }

    @Bean
    @ConditionalOnProperty(
            name = "persistence-in-memory",
            havingValue = "false",
            matchIfMissing = true
    )
    Tasks jNoSQLTasks(
            @Database(DatabaseType.DOCUMENT)
            jakarta.nosql.Template template,
            com.example.demo.persistence.jnosql.EntityMapper mapper) {
        return new com.example.demo.persistence.jnosql.TasksJNoSQL(template, mapper);
    }


}
