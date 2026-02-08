package com.example.demo.persistence.jnosql;

import jakarta.nosql.Column;
import jakarta.nosql.Entity;
import jakarta.nosql.Id;

import java.util.UUID;

@Entity("tasks")
public record TaskEntity(
        @Id
        String id,
        @Column
        String title,
        @Column
        String description,
        @Column
        boolean completed) {

    public TaskEntity {
        if (id == null)
            id = UUID.randomUUID().toString();
    }

    public static TaskEntity of(String id, String title, String description, boolean completed) {
        return new TaskEntity(id, title, description, completed);
    }

    public TaskEntity changeTitle(String title) {
        return new TaskEntity(id, title, description, completed);
    }

    public TaskEntity changeDescription(String description) {
        return new TaskEntity(id, title, description, completed);
    }

    public TaskEntity changeCompleted(boolean completed) {
        return new TaskEntity(id, title, description, completed);
    }

}
