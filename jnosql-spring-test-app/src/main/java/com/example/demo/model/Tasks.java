package com.example.demo.model;

import java.util.List;
import java.util.Optional;

public interface Tasks {

    Task registerTask(Task task);

    Task updateTask(Task task);

    boolean unregisterTask(Task task);

    Optional<Task> findTaskById(String id);

    long size();

    List<Task> listAllTasks();
}
