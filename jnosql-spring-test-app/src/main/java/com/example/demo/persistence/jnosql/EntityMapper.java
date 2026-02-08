package com.example.demo.persistence.jnosql;

import com.example.demo.model.Task;
import org.springframework.stereotype.Service;

@Service
public class EntityMapper {

    public TaskEntity fromModel(Task task) {
        return TaskEntity.of(
                task.id(),
                task.title(),
                task.description(),
                task.completed()
        );
    }

    public Task toModel(TaskEntity entity) {
        return new Task(
                entity.id(),
                entity.title(),
                entity.description(),
                entity.completed()
        );
    }
}
