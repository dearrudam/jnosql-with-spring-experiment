package com.example.demo.controller;

import com.example.demo.model.Task;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DisplayName("Task API Integration Tests")
class TaskControllerIntegrationTest {

    @LocalServerPort
    private int port;

    private final TestRestTemplate restTemplate = new TestRestTemplate();

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/api/tasks";
    }

    @Test
    @DisplayName("Should retrieve all tasks successfully")
    void shouldGetAllTasks() {
        ResponseEntity<Task[]> response = restTemplate.getForEntity(baseUrl, Task[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody()).hasSizeGreaterThan(0);
    }

    @Test
    @DisplayName("Should return 404 when task not found")
    void shouldReturn404ForNonExistentTask() {
        ResponseEntity<Task> response = restTemplate.getForEntity(baseUrl + "/999", Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("Should create a new task successfully")
    void shouldCreateTask() {
        Task newTask = new Task(null, "New Task", "Test description", false);

        ResponseEntity<Task> response = restTemplate.postForEntity(baseUrl, newTask, Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Task actual = getBody(response);
        assertThat(actual).isNotNull();
        assertThat(actual.id()).isNotNull();
        assertThat(actual.title()).isEqualTo("New Task");
        assertThat(actual.description()).isEqualTo("Test description");
        assertThat(actual.completed()).isFalse();

        response = restTemplate.getForEntity(baseUrl + "/" + actual.id() , Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().id()).isEqualTo(actual.id());
        assertThat(response.getBody().title()).isEqualTo(actual.title());
        assertThat(response.getBody().description()).isEqualTo(actual.description());
        assertThat(response.getBody().completed()).isEqualTo(actual.completed());
    }

    private static @Nullable Task getBody(ResponseEntity<Task> response) {
        return response.getBody();
    }

    @Test
    @DisplayName("Should update an existing task")
    void shouldUpdateTask() {
        // First, create a task
        Task newTask = new Task(null, "Task to Update", "Original description", false);
        ResponseEntity<Task> createResponse = restTemplate.postForEntity(baseUrl, newTask, Task.class);
        String taskId = createResponse.getBody().id();

        // Update the task
        Task updatedTask = new Task(taskId, "Updated Task", "Updated description", true);
        HttpEntity<Task> requestEntity = new HttpEntity<>(updatedTask);
        ResponseEntity<Task> updateResponse = restTemplate.exchange(
                baseUrl + "/" + taskId,
                HttpMethod.PUT,
                requestEntity,
                Task.class);

        assertThat(updateResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(updateResponse.getBody()).isNotNull();
        assertThat(updateResponse.getBody().title()).isEqualTo("Updated Task");
        assertThat(updateResponse.getBody().description()).isEqualTo("Updated description");
        assertThat(updateResponse.getBody().completed()).isTrue();
    }

    @Test
    @DisplayName("Should return 404 when updating non-existent task")
    void shouldReturn404WhenUpdatingNonExistentTask() {
        Task task = new Task(UUID.randomUUID().toString(), "Non-existent", "Description", false);
        HttpEntity<Task> requestEntity = new HttpEntity<>(task);

        ResponseEntity<Task> response = restTemplate.exchange(
                baseUrl + "/999",
                HttpMethod.PUT,
                requestEntity,
                Task.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("Should delete a task successfully")
    void shouldDeleteTask() {
        // First, create a task
        Task newTask = new Task(null, "Task to Delete", "Will be deleted", false);
        ResponseEntity<Task> createResponse = restTemplate.postForEntity(baseUrl, newTask, Task.class);
        String taskId = createResponse.getBody().id();

        // Delete the task
        ResponseEntity<Void> deleteResponse = restTemplate.exchange(
                baseUrl + "/" + taskId,
                HttpMethod.DELETE,
                null,
                Void.class);

        assertThat(deleteResponse.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);

        // Verify task is deleted
        ResponseEntity<Task> getResponse = restTemplate.getForEntity(baseUrl + "/" + taskId, Task.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("Should return 404 when deleting non-existent task")
    void shouldReturn404WhenDeletingNonExistentTask() {
        ResponseEntity<Void> response = restTemplate.exchange(
                baseUrl + "/999",
                HttpMethod.DELETE,
                null,
                Void.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
