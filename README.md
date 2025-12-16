# Planner API

## Description
Planner API is a backend service for the "Zovko Household Planner". It provides the necessary API endpoints to manage household planning activities.

## Technology Stack
- **Java:** 21
- **Framework:** Spring Boot
- **Database:** MongoDB
- **Build Tool:** Maven
- **Documentation:** SpringDoc OpenAPI (Swagger)

## Prerequisites
Before you begin, ensure you have the following installed:
- [JDK 21](https://adoptium.net/)
- [Maven](https://maven.apache.org/) (optional, wrapper provided)
- [MongoDB](https://www.mongodb.com/try/download/community) (running locally or a connection string to a remote instance)

## Getting Started

### 1. Clone the repository
```bash
git clone <repository-url>
cd planner-api
```

### 2. Configuration
The application configuration is located in `src/main/resources`.
- `application.properties`: Main configuration.
- `application-local.properties`: Local environment specific configuration.
- `application-prod.properties`: Production environment specific configuration.

Ensure your MongoDB instance is running. By default, Spring Boot tries to connect to `localhost:27017`. You may need to configure `spring.data.mongodb.uri` in the properties file if your setup differs.

### 3. Build the project
Use the Maven wrapper to build the project:
```bash
./mvnw clean install
```

### 4. Run the application
Run the application using the Spring Boot Maven plugin:
```bash
./mvnw spring-boot:run
```
Or run the built JAR file:
```bash
java -jar target/planner-api-0.0.1-SNAPSHOT.jar
```

The application will start on port `8080` (default).

## API Documentation
This project uses **SpringDoc OpenAPI** for API documentation.
Once the application is running, you can access the Swagger UI at:

http://localhost:8080/swagger-ui/index.html

## Endpoints

### Health Check
- **URL:** `/api/healthcheck`
- **Method:** `GET`
- **Description:** Returns the status of the API to ensure it is running correctly.
- **Response:**
    ```json
    {
      "success": true,
      "message": "Healthcheck successful",
      "data": "OK"
    }
    ```

## Development
This project uses **Lombok** to reduce boilerplate code. Ensure your IDE has the Lombok plugin installed and annotation processing enabled.
