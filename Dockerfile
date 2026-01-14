# Base image with Java 21
FROM eclipse-temurin:21-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy the Spring Boot JAR
COPY target/order-management-service-0.0.1-SNAPSHOT.jar order-management-service.jar

# Expose application port
EXPOSE 8095

# Run the application
ENTRYPOINT ["java", "-jar", "order-management-service.jar"]

