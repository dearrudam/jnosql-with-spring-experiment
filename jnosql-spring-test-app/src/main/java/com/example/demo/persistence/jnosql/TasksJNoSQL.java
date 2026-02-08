package com.example.demo.persistence.jnosql;

import com.example.demo.model.Task;
import com.example.demo.model.Tasks;
import jakarta.nosql.Template;

import java.util.List;
import java.util.Optional;

import static java.util.Optional.ofNullable;

public class TasksJNoSQL implements Tasks {

    private final Template template;
    private final EntityMapper mapper;

    public TasksJNoSQL(
            Template template,
            EntityMapper mapper) {
        this.template = template;
        this.mapper = mapper;
    }

    @Override
    public Task registerTask(Task task) {
        return ofNullable(task)
                .map(mapper::fromModel)
                .map(template::insert)
                .map(mapper::toModel)
                .orElse(null);
    }

    @Override
    public Task updateTask(Task task) {
        return ofNullable(task)
                .map(mapper::fromModel)
                .map(template::update)
                .map(mapper::toModel)
                .orElse(null);
    }

    @Override
    public boolean unregisterTask(Task task) {
        return ofNullable(task)
                .map(Task::id)
                .map(id -> {
                    template.delete(TaskEntity.class, id);
                    return true;
                }).orElse(false);
    }

    @Override
    public Optional<Task> findTaskById(String id) {
        return template.find(TaskEntity.class, id)
                .map(mapper::toModel);
    }

    @Override
    public long size() {
        return template.select(TaskEntity.class).count();
    }

    @Override
    public List<Task> listAllTasks() {
        return template.select(TaskEntity.class)
                .result()
                .stream()
                .filter(TaskEntity.class::isInstance)
                .map(TaskEntity.class::cast)
                .map(mapper::toModel).toList();
    }
}
