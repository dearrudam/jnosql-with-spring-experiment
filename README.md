# JNoSQL with Spring

An experimental multi-module Maven project exploring the integration of [Jakarta NoSQL](https://jakarta.ee/specifications/nosql/) (via [Eclipse JNoSQL](https://www.jnosql.org/)) with [Spring Boot](https://spring.io/projects/spring-boot) applications.

## 📋 Overview

This project provides a Spring Boot extension that supplies a `jakarta.nosql.Template` implementation via Eclipse JNoSQL, enabling convenient Jakarta NoSQL usage in Spring Boot applications while leveraging Spring Boot's auto-configuration and dependency management.

The extension handles Spring-specific concerns like entity conversion, dependency injection, and Spring Boot auto-configuration, making JNoSQL seamlessly integrable into Spring Boot applications.

## 🏗️ Project Structure

This is a multi-module Maven project with the following structure:

```
jnosql-with-spring/
├── pom.xml                          # Parent POM (aggregator)
├── .gitignore                       # Git ignore configuration
├── README.md                        # This file
├── jnosql-spring-extension/         # Extension module
│   ├── pom.xml
│   └── src/
└── jnosql-spring-test-app/          # Test application module
    ├── pom.xml
    ├── src/
    └── ... (application files)
```

### Modules

#### **jnosql-spring-extension** (Core Extension)
- Provides a `jakarta.nosql.Template` implementation via Eclipse JNoSQL
- Spring Boot auto-configuration for easy integration
- Handles Spring-specific concerns: entity conversion, dependency injection
- Supports experimental MongoDB and Couchbase drivers
- **Version**: 1.0.0-SNAPSHOT
- **Java**: 21

#### **jnosql-spring-test-app** (Test Application)
- Test application for validating the jnosql-spring-extension
- Demonstrates proper integration of the extension with Spring Boot
- REST API endpoints for managing tasks with Jakarta NoSQL
- Integration tests and configuration examples
- **Version**: 0.0.1-SNAPSHOT
- **Java**: 21

## 🛠️ Technology Stack

- **Java**: 21
- **Spring Boot**: 4.0.0
- **Jakarta NoSQL API**: `jakarta.nosql.Template` specification
- **Eclipse JNoSQL**: 1.2.0-SNAPSHOT (with custom CDI-aware adaptation)
  - **Experimental Database Drivers**:
    - MongoDB (experimental)
    - Couchbase (experimental)
- **Adapted JNoSQL Implementation**: Custom builder classes and CDI instantiation patterns
- **Jakarta**: CDI & Injection API
- **Testing**: JUnit 5, Spring Boot Test, TestContainers

## ✨ Features & Scope

### Included Features

- ✅ **Jakarta NoSQL Template API** - Full `jakarta.nosql.Template` implementation
- ✅ **Spring Boot Auto-Configuration** - Automatic configuration of JNoSQL beans
- ✅ **Spring Integration** - Entity conversion, dependency injection, lifecycle management
- ✅ **Experimental MongoDB** - Support for MongoDB via Eclipse JNoSQL (experimental)
- ✅ **Experimental Couchbase** - Support for Couchbase via Eclipse JNoSQL (experimental)
- ✅ **Jakarta CDI/Inject API** - Full Jakarta Enterprise standards support

### Experimental Status

- 🧪 **MongoDB Driver** - Experimental implementation
- 🧪 **Couchbase Driver** - Experimental implementation

These drivers are included as experimental flavors to demonstrate the extension's capabilities and are available for testing and evaluation purposes.

### Current Limitations

- ⏳ **Single Template Implementation** - Currently provides `jakarta.nosql.Template` only
- ⏳ **Limited Database Support** - Only MongoDB and Couchbase are currently supported
- ⏳ **No Additional JNoSQL Features** - Advanced JNoSQL features beyond the Template API are not yet integrated

## 🔧 Adapted JNoSQL Implementation

This extension uses an **adapted version of Eclipse JNoSQL** specifically designed for seamless Spring Boot and CDI integration.

### Adaptation Overview

The adapted JNoSQL implementation provides:

- **CDI Instantiation** - Custom CDI-aware bean instantiation patterns for JNoSQL components
- **Builder Pattern** - Custom builder classes for template instantiation:
  - `MongoDBTemplate` builder with CDI support
  - `CouchbaseTemplate` builder with CDI support
- **Spring Integration** - Additional adapted classes for Spring-specific concerns
- **Lifecycle Management** - Proper handling of Spring and CDI lifecycles

### Technical Details

- **Builder-based Architecture**: Templates are instantiated using a builder pattern that respects both CDI and Spring lifecycles
- **Adapted Classes**: Multiple custom classes have been developed to bridge JNoSQL with Spring Boot's auto-configuration mechanism
- **CDI Compatibility**: Full compatibility with Jakarta CDI specifications and Spring Boot's CDI integration

### Future Release

The complete adapted JNoSQL implementation will be **published as a separate project on GitHub** in the near future. This will allow other projects to leverage the CDI-aware adaptations and builder patterns independently of this Spring Boot extension.

Stay tuned for updates on the separate GitHub repository release!

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.8.0+
- (Optional) Docker for running NoSQL databases with TestContainers

### Building the Project

Clone the repository and build all modules:

```bash
# Navigate to the project root
cd jnosql-with-spring

# Build the entire multi-module project
mvn clean install

# Or just compile without running tests
mvn clean compile
```

### Running the Example Application

```bash
cd jnosql-spring-test-app
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📦 Dependency Management

The parent `pom.xml` centralizes dependency management for all modules:

- **Spring Boot BOM** - Manages all Spring Boot dependencies
- **Jakarta NoSQL Template** - Manages Jakarta NoSQL API dependencies
- **Eclipse JNoSQL** - Manages experimental MongoDB and Couchbase drivers
- **Jakarta APIs** - Manages CDI and injection APIs
- **Testing** - Manages test framework versions

This ensures version consistency across all modules and simplifies maintenance.

## 🔧 Configuration

### Parent POM Properties

The parent POM defines these key properties:

```xml
<java.version>21</java.version>
<spring.boot.version>4.0.0</spring.boot.version>
<jnosql.version>1.2.0-SNAPSHOT</jnosql.version>
<junit.version>5.10.2</junit.version>
```

### Module-Specific Configuration

Each module can override or extend these properties as needed while maintaining consistency.

## 📝 Project Goals

This experiment aims to:

1. **Jakarta NoSQL Integration**: Provide seamless `jakarta.nosql.Template` integration with Spring Boot
2. **Spring Boot Auto-Configuration**: Develop reusable Spring Boot auto-configuration components for Jakarta NoSQL
3. **Database Driver Support**: Evaluate and support experimental MongoDB and Couchbase drivers
4. **Best Practices**: Establish best practices for using Jakarta NoSQL in Spring Boot applications
5. **Developer Experience**: Simplify the developer experience when working with Jakarta NoSQL in Spring Boot

## 📚 Documentation

For more information, see the documentation in individual modules:

- [`jnosql-spring-extension/README.md`](./jnosql-spring-extension/README.md)
- [`jnosql-spring-test-app/README.md`](./jnosql-spring-test-app/README.md)

## 🧪 Testing

Run all tests in the project:

```bash
mvn test
```

Run tests for a specific module:

```bash
cd spring-boot-hello-world
mvn test
```

## 🐛 Building Issues

### Maven Compilation Errors

If you encounter compilation errors related to missing versions:

1. Ensure the parent POM is properly recognized
2. Run `mvn clean install` to update all dependencies
3. If using IntelliJ IDEA, invalidate caches and restart: `File > Invalidate Caches > Invalidate and Restart`

## 🔗 Related Links

- [Jakarta NoSQL Specification](https://jakarta.ee/specifications/nosql/)
- [Eclipse JNoSQL Official Website](https://www.jnosql.org/)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Maven Documentation](https://maven.apache.org/)

## 📄 License

This project is an experimental exploration. Please refer to individual module documentation for licensing information.

## 👥 Contributing

This is an experimental project. Contributions and feedback are welcome!

## 🤝 Support

For issues or questions:
1. Check the individual module READMEs
2. Review the example application implementation
3. Consult JNoSQL and Spring Boot documentation

---

**Last Updated**: February 2026

**Status**: 🧪 Experimental - This project is in active exploration and development
