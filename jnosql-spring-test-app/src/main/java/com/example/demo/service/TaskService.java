package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.model.Tasks;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {

    private final Tasks tasks;

    public TaskService(Tasks tasks) {
        this.tasks = tasks;
        // Initialize with some sample tasks
        createTaskIfNeeded(new Task("4ef1db4f-f37c-468e-88c2-77f30a0264c9", "Learn Spring Boot 4.0", "Explore new features in Spring Boot 4.0", false));
        createTaskIfNeeded(new Task("fcebfa41-ad41-4c54-b7ba-54a62cb77122", "Setup Docker", "Create Dockerfile and docker-compose.yml", false));
        createTaskIfNeeded(new Task("3eee1ab8-ec18-49bf-88bb-bdaf902aa750", "Write tests", "Add comprehensive integration tests", true));
    }

    public List<Task> getAllTasks() {
        return tasks.listAllTasks();
    }

    public Optional<Task> getTaskById(String id) {
        return tasks.findTaskById(id);
    }

    public Task createTaskIfNeeded(Task task) {
        return tasks.findTaskById(task.id())
                .map(t -> tasks.updateTask(task))
                .orElseGet(() -> tasks.registerTask(task));
    }

    public Optional<Task> updateTask(String id, Task updatedTask) {
        return tasks.findTaskById(id)
                .map(existingTask -> {
                    Task taskToUpdate = Task.withId(id)
                            .title(updatedTask.title())
                            .description(updatedTask.description())
                            .completed(updatedTask.completed())
                            .build();
                    return tasks.updateTask(taskToUpdate);
                });
    }

    public boolean deleteTask(String id) {
        return tasks.findTaskById(id)
                .map(tasks::unregisterTask)
                .orElse(false);
    }

    public long getTaskCount() {
        return tasks.size();
    }
}
