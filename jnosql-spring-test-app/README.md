# Spring Boot 4.0 Demo Application

A comprehensive Spring Boot 4.0 application showcasing modern features including REST APIs, Actuator monitoring, comprehensive testing, and Docker support with Java 21 Virtual Threads.

## 🚀 Features

- **Spring Boot 4.0.0**: Latest version with Spring Framework 7.0 and Jakarta EE 11
- **Java 21**: Modern Java features including **Virtual Threads** enabled
- **REST API**: Full CRUD operations for Task management
- **Spring Boot Actuator**: Health checks, metrics, and monitoring endpoints
- **Comprehensive Testing**: 30 integration tests with AssertJ assertions
- **Docker Support**: Multi-stage Dockerfile and docker-compose.yml
- **Production-Ready**: Optimized JVM settings and security best practices

## 📁 Project Structure

```
spring-boot-hello-world/
├── Dockerfile                          # Multi-stage Docker build
├── docker-compose.yml                  # Docker Compose configuration
├── .dockerignore                       # Docker ignore file
├── pom.xml                             # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── Application.java        # Main application class
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java # REST API controller
│   │   │   ├── model/
│   │   │   │   └── Task.java           # Task entity
│   │   │   └── service/
│   │   │       └── TaskService.java    # Business logic
│   │   └── resources/
│   │       └── application.properties  # Application configuration
│   └── test/java/com/example/demo/
│       ├── ApplicationIntegrationTest.java        # Integration tests
│       ├── ApplicationMockMvcIntegrationTest.java # MockMvc tests
│       ├── actuator/
│       │   └── ActuatorIntegrationTest.java       # Actuator tests
│       └── controller/
│           └── TaskControllerIntegrationTest.java # API tests
├── README.md                           # This file
├── QUICKSTART.md                       # Quick start guide
├── UPGRADE.md                          # Upgrade history
└── TESTS.md                            # Test documentation
```

## 🎯 What's Included

### Core Dependencies
- **Spring Boot Web**: REST API with embedded Tomcat 11
- **Spring Boot Actuator**: Production-ready monitoring and management
- **Spring Boot Test**: Comprehensive testing framework
- **AssertJ**: Fluent assertions for tests

### Key Features
1. **Virtual Threads**: Java 21's lightweight threading enabled via `spring.threads.virtual.enabled=true`
2. **Actuator Endpoints**: `/actuator/health`, `/actuator/info`, `/actuator/metrics`, `/actuator/env`
3. **REST API**: Full CRUD operations at `/api/tasks`
4. **30 Integration Tests**: Covering all endpoints with AssertJ assertions
5. **Docker Support**: Production-ready containerization with health checks

## 🏃 Quick Start

### Prerequisites
- Java 21 or higher
- Maven 3.9 or higher
- Docker (optional, for containerization)

### Run Locally with Maven
```bash
# Clone or navigate to the project
cd spring-boot-hello-world

# Run the application
mvn spring-boot:run
```

### Run with Docker
```bash
# Build and run with Docker Compose
docker-compose up --build

# Or build and run manually
docker build -t spring-boot-hello-world .
docker run -p 8080:8080 spring-boot-hello-world
```

### Build Executable JAR
```bash
mvn clean package
java -jar target/spring-boot-hello-world-0.0.1-SNAPSHOT.jar
```

## 🔧 API Endpoints

### Home Endpoint
```bash
GET http://localhost:8080/
# Response: Hello World! Visit /actuator for monitoring endpoints.
```

### Task API Endpoints
```bash
# Get all tasks
GET http://localhost:8080/api/tasks

# Get task by ID
GET http://localhost:8080/api/tasks/{id}

# Create a new task
POST http://localhost:8080/api/tasks
Content-Type: application/json
{
  "title": "My Task",
  "description": "Task description",
  "completed": false
}

# Update a task
PUT http://localhost:8080/api/tasks/{id}
Content-Type: application/json
{
  "id": 1,
  "title": "Updated Task",
  "description": "Updated description",
  "completed": true
}

# Delete a task
DELETE http://localhost:8080/api/tasks/{id}
```

### Actuator Endpoints
```bash
# Health check
GET http://localhost:8080/actuator/health

# Application info
GET http://localhost:8080/actuator/info

# Metrics
GET http://localhost:8080/actuator/metrics

# Environment properties
GET http://localhost:8080/actuator/env
```

## 🧪 Running Tests

```bash
# Run all tests (30 integration tests)
mvn test

# Run specific test class
mvn test -Dtest=TaskControllerIntegrationTest
mvn test -Dtest=ActuatorIntegrationTest

# Run with coverage
mvn clean test jacoco:report
```

### Test Summary
- **30 Total Tests** ✅
- **8 Tests**: ApplicationIntegrationTest (TestRestTemplate)
- **8 Tests**: ApplicationMockMvcIntegrationTest (MockMvc)
- **8 Tests**: TaskControllerIntegrationTest (Task API)
- **6 Tests**: ActuatorIntegrationTest (Actuator endpoints)

## 🐳 Docker

### Dockerfile Features
- **Multi-stage build**: Reduces final image size
- **Eclipse Temurin**: Official OpenJDK distribution
- **Non-root user**: Security best practice
- **Health check**: Automatic health monitoring
- **Optimized JVM**: Container-aware settings

### Build Docker Image
```bash
docker build -t spring-boot-hello-world:latest .
```

### Run with Docker Compose
```bash
# Start the application
docker-compose up -d

# View logs
docker-compose logs -f

# Stop the application
docker-compose down
```

### JVM Options in Docker
The Dockerfile includes optimized JVM settings:
- `-XX:+UseContainerSupport`: Container-aware JVM
- `-XX:MaxRAMPercentage=75.0`: Use up to 75% of container memory
- `-XX:+UseStringDeduplication`: Optimize memory usage
- Virtual Threads enabled automatically via application.properties

## ⚙️ Configuration

### application.properties
```properties
# Application name
spring.application.name=Spring Boot Hello World

# Virtual Threads (Java 21)
spring.threads.virtual.enabled=true

# Actuator Configuration
management.endpoints.web.exposure.include=health,info,metrics,env
management.endpoint.health.show-details=always
management.info.env.enabled=true

# Application Info
info.app.name=Spring Boot Hello World
info.app.description=A Spring Boot 4.0 application with Actuator and OpenAPI
info.app.version=@project.version@
info.app.java.version=@java.version@
```

## 🔍 Monitoring

### Health Check
```bash
curl http://localhost:8080/actuator/health | jq
```

Response includes:
- Overall status (UP/DOWN)
- Disk space details
- Liveness state
- Readiness state
- SSL certificate status

### Metrics
```bash
# List all available metrics
curl http://localhost:8080/actuator/metrics | jq

# Get specific metric
curl http://localhost:8080/actuator/metrics/jvm.memory.used | jq
```

## 📊 Technology Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| Spring Boot | 4.0.0 | Application framework |
| Spring Framework | 7.0.1 | Core framework |
| Java | 21 | Programming language |
| Jakarta EE | 11 | Enterprise standards |
| Tomcat | 11.0.14 | Embedded server |
| JUnit Jupiter | 6.0.1 | Testing framework |
| AssertJ | 3.27.6 | Fluent assertions |
| Maven | 3.9+ | Build tool |

## 🚀 Advanced Features

### Virtual Threads
This application uses Java 21's Virtual Threads for improved scalability:
```properties
spring.threads.virtual.enabled=true
```

Virtual Threads allow handling thousands of concurrent requests with minimal memory overhead.

### Actuator Monitoring
Built-in endpoints for production monitoring:
- **Health**: Application health status
- **Info**: Application metadata
- **Metrics**: JVM and application metrics
- **Env**: Configuration properties

## 📝 API Examples

### Create and Manage Tasks

```bash
# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Learn Spring Boot 4.0",
    "description": "Explore new features",
    "completed": false
  }'

# Get all tasks
curl http://localhost:8080/api/tasks | jq

# Update a task
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "title": "Learn Spring Boot 4.0",
    "description": "Completed learning",
    "completed": true
  }'

# Delete a task
curl -X DELETE http://localhost:8080/api/tasks/1
```

## 🔐 Security

### Docker Security Features
- Non-root user (`spring:spring`)
- Minimal base image (Alpine Linux)
- Health checks enabled
- No unnecessary packages

### Production Recommendations
- Enable HTTPS/TLS
- Add Spring Security
- Configure CORS policies
- Use secrets management
- Enable audit logging

## 📚 Documentation

- [QUICKSTART.md](QUICKSTART.md) - Quick start guide
- [UPGRADE.md](UPGRADE.md) - Upgrade history and breaking changes
- [TESTS.md](TESTS.md) - Detailed test documentation

## 🔗 Resources

- [Spring Boot 4.0 Documentation](https://spring.io/projects/spring-boot)
- [Spring Boot 4.0 Release Notes](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-4.0-Release-Notes)
- [Spring Framework 7.0](https://docs.spring.io/spring-framework/reference/7.0/)
- [Java 21 Features](https://openjdk.org/projects/jdk/21/)
- [Spring Boot Actuator](https://docs.spring.io/spring-boot/reference/actuator/)
- [Virtual Threads](https://openjdk.org/jeps/444)

## 🤝 Contributing

This is a demo/learning project. Feel free to fork and experiment!

## 📄 License

This project is open source and available under the MIT License.

---

**Built with ❤️ using Spring Boot 4.0 and Java 21**
