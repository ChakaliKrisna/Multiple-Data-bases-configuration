# Multiple Database Configuration

A Spring Boot sample project with JPA and runtime drivers for MySQL and PostgreSQL. The repository is organized as a Maven application with code under `src`.

## Technology

- Java 21
- Spring Boot 3.3.4
- Spring Data JPA / Hibernate
- MySQL and PostgreSQL JDBC drivers
- Spring Web, Maven

## Layout

- `src/` — application source and configuration
- `pom.xml` — dependency and build configuration
- Maven wrapper files — reproducible Maven entry point

The declared drivers establish database support dependencies, but do not by themselves prove that both connections are configured or used. Review the datasource configuration and repository setup in source for the implemented design.

## Run

Requires JDK 21 and Maven. Configure database URLs and credentials as local values (do not commit secrets), then run:

```bash
./mvnw test
./mvnw spring-boot:run
```

No API endpoint inventory is documented because it has not been verified from controllers.
