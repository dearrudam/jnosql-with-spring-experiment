package com.example.demo.persistence.inmemory;

import com.example.demo.model.Task;
import com.example.demo.model.Tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static java.util.Optional.ofNullable;

public class TasksInMemory implements Tasks {

    private final ConcurrentHashMap<String, Task> tasks = new ConcurrentHashMap<>();

    @Override
    public Task registerTask(Task task) {
        return ofNullable(task)
                .map(task1 -> {
                    String id = ofNullable(task.id())
                            .orElseGet(UUID.randomUUID()::toString);

                    Task newTask = Task.withId(id)
                            .title(task1.title())
                            .description(task1.description())
                            .completed(task1.completed())
                            .build();
                    tasks.put(id, newTask);
                    return newTask;
                })
                .orElse(null);
    }

    @Override
    public Task updateTask(Task task) {
        return registerTask(task);
    }

    @Override
    public Optional<Task> findTaskById(String id) {
        return ofNullable(id)
                .map(tasks::get);
    }

    @Override
    public long size() {
        return tasks.size();
    }

    @Override
    public boolean unregisterTask(Task task) {
        return ofNullable(task)
                .map(Task::id)
                .map(t-> tasks.remove(t) != null)
                .orElse(false);
    }

    @Override
    public List<Task> listAllTasks() {
        return new ArrayList<>(tasks.values());
    }
}
