# API Documentation

## Overview

This document describes all available REST API endpoints in the Spring Boot 4.0 Demo Application.

## Base URL

```
http://localhost:8080
```

## Endpoints

### 1. Home Endpoint

#### GET `/`

Returns a welcome message.

**Request:**
```bash
curl http://localhost:8080/
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: text/plain;charset=UTF-8
- **Body**:
```
Hello World! Visit /actuator for monitoring endpoints.
```

---

## Task Management API

Base path: `/api/tasks`

### 2. Get All Tasks

#### GET `/api/tasks`

Retrieves all tasks.

**Request:**
```bash
curl http://localhost:8080/api/tasks
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
[
  {
    "id": 1,
    "title": "Learn Spring Boot 4.0",
    "description": "Explore new features in Spring Boot 4.0",
    "completed": false
  },
  {
    "id": 2,
    "title": "Setup Docker",
    "description": "Create Dockerfile and docker-compose.yml",
    "completed": false
  },
  {
    "id": 3,
    "title": "Write tests",
    "description": "Add comprehensive integration tests",
    "completed": true
  }
]
```

### 3. Get Task by ID

#### GET `/api/tasks/{id}`

Retrieves a specific task by its ID.

**Parameters:**
- `id` (path parameter): Task ID

**Request:**
```bash
curl http://localhost:8080/api/tasks/1
```

**Success Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
{
  "id": 1,
  "title": "Learn Spring Boot 4.0",
  "description": "Explore new features in Spring Boot 4.0",
  "completed": false
}
```

**Error Response:**
- **Status**: 404 Not Found (when task doesn't exist)

### 4. Create Task

#### POST `/api/tasks`

Creates a new task.

**Request Headers:**
- `Content-Type: application/json`

**Request Body:**
```json
{
  "title": "New Task",
  "description": "Task description",
  "completed": false
}
```

**Request:**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Deploy to production",
    "description": "Deploy the application to production environment",
    "completed": false
  }'
```

**Response:**
- **Status**: 201 Created
- **Content-Type**: application/json
- **Body**:
```json
{
  "id": 4,
  "title": "Deploy to production",
  "description": "Deploy the application to production environment",
  "completed": false
}
```

### 5. Update Task

#### PUT `/api/tasks/{id}`

Updates an existing task.

**Parameters:**
- `id` (path parameter): Task ID

**Request Headers:**
- `Content-Type: application/json`

**Request Body:**
```json
{
  "id": 1,
  "title": "Updated Task Title",
  "description": "Updated task description",
  "completed": true
}
```

**Request:**
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "title": "Learn Spring Boot 4.0",
    "description": "Completed learning all features",
    "completed": true
  }'
```

**Success Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
{
  "id": 1,
  "title": "Learn Spring Boot 4.0",
  "description": "Completed learning all features",
  "completed": true
}
```

**Error Response:**
- **Status**: 404 Not Found (when task doesn't exist)

### 6. Delete Task

#### DELETE `/api/tasks/{id}`

Deletes a task.

**Parameters:**
- `id` (path parameter): Task ID

**Request:**
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

**Success Response:**
- **Status**: 204 No Content

**Error Response:**
- **Status**: 404 Not Found (when task doesn't exist)

---

## Actuator Endpoints

Base path: `/actuator`

### 7. Health Check

#### GET `/actuator/health`

Returns the health status of the application.

**Request:**
```bash
curl http://localhost:8080/actuator/health | jq
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
{
  "status": "UP",
  "components": {
    "diskSpace": {
      "status": "UP",
      "details": {
        "total": 403383848960,
        "free": 150353260544,
        "threshold": 10485760,
        "path": "/path/to/app",
        "exists": true
      }
    },
    "livenessState": {
      "status": "UP"
    },
    "ping": {
      "status": "UP"
    },
    "readinessState": {
      "status": "UP"
    },
    "ssl": {
      "status": "UP",
      "details": {
        "expiringChains": [],
        "invalidChains": [],
        "validChains": []
      }
    }
  },
  "groups": [
    "liveness",
    "readiness"
  ]
}
```

### 8. Application Info

#### GET `/actuator/info`

Returns application information.

**Request:**
```bash
curl http://localhost:8080/actuator/info | jq
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
{
  "app": {
    "name": "Spring Boot Hello World",
    "description": "A Spring Boot 4.0 application with Actuator and OpenAPI",
    "version": "0.0.1-SNAPSHOT",
    "java": {
      "version": "21"
    }
  }
}
```

### 9. Metrics

#### GET `/actuator/metrics`

Lists all available metrics.

**Request:**
```bash
curl http://localhost:8080/actuator/metrics | jq
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- **Body**:
```json
{
  "names": [
    "application.ready.time",
    "application.started.time",
    "disk.free",
    "disk.total",
    "executor.active",
    "http.server.requests",
    "jvm.buffer.count",
    "jvm.buffer.memory.used",
    "jvm.buffer.total.capacity",
    "jvm.classes.loaded",
    "jvm.classes.unloaded",
    "jvm.gc.live.data.size",
    "jvm.gc.max.data.size",
    "jvm.gc.memory.allocated",
    "jvm.gc.memory.promoted",
    "jvm.gc.overhead",
    "jvm.gc.pause",
    "jvm.info",
    "jvm.memory.committed",
    "jvm.memory.max",
    "jvm.memory.usage.after.gc",
    "jvm.memory.used",
    "jvm.threads.daemon",
    "jvm.threads.live",
    "jvm.threads.peak",
    "jvm.threads.started",
    "jvm.threads.states",
    "logback.events",
    "process.cpu.usage",
    "process.start.time",
    "process.uptime",
    "system.cpu.count",
    "system.cpu.usage",
    "tomcat.sessions.active.current",
    "tomcat.sessions.active.max",
    "tomcat.sessions.alive.max",
    "tomcat.sessions.created",
    "tomcat.sessions.expired",
    "tomcat.sessions.rejected"
  ]
}
```

#### GET `/actuator/metrics/{metricName}`

Get a specific metric value.

**Request:**
```bash
curl http://localhost:8080/actuator/metrics/jvm.memory.used | jq
```

### 10. Environment

#### GET `/actuator/env`

Returns environment properties.

**Request:**
```bash
curl http://localhost:8080/actuator/env | jq
```

**Response:**
- **Status**: 200 OK
- **Content-Type**: application/json
- Contains all application properties, system properties, and environment variables

---

## Error Responses

### Common HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Request successful |
| 201 Created | Resource created successfully |
| 204 No Content | Request successful, no content to return |
| 404 Not Found | Resource not found |
| 500 Internal Server Error | Server error occurred |

### Error Response Format

```json
{
  "timestamp": "2024-02-02T08:00:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/tasks/999"
}
```

---

## Testing with cURL

### Complete Workflow Example

```bash
# 1. Check application health
curl http://localhost:8080/actuator/health

# 2. Get all tasks
curl http://localhost:8080/api/tasks

# 3. Create a new task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test API",
    "description": "Testing the REST API",
    "completed": false
  }'

# 4. Get the created task (assuming ID is 4)
curl http://localhost:8080/api/tasks/4

# 5. Update the task
curl -X PUT http://localhost:8080/api/tasks/4 \
  -H "Content-Type: application/json" \
  -d '{
    "id": 4,
    "title": "Test API",
    "description": "API testing completed",
    "completed": true
  }'

# 6. Delete the task
curl -X DELETE http://localhost:8080/api/tasks/4

# 7. Verify deletion (should return 404)
curl -i http://localhost:8080/api/tasks/4
```

---

## Additional Notes

### Virtual Threads

This application uses Java 21's Virtual Threads for improved performance. No special API calls are needed - Spring Boot automatically uses Virtual Threads for request processing when enabled.

### Content Negotiation

All API endpoints support JSON format. Content-Type headers are:
- Request: `application/json`
- Response: `application/json`

### CORS

CORS is not configured in this demo. Add CORS configuration if accessing from a different origin.

### Authentication

This demo does not include authentication. In production, add Spring Security for authentication and authorization.

---

## Postman Collection

You can import the following endpoints into Postman:

1. Create a new collection "Spring Boot 4.0 Demo"
2. Add requests for each endpoint listed above
3. Set base URL to `http://localhost:8080`
4. For POST/PUT requests, set Content-Type header to `application/json`

---

For more information, see the [README.md](README.md) file.
