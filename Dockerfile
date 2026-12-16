# Stage 1: Build application
FROM maven:3.9-eclipse-temurin-23 AS build

WORKDIR /app

# Copy Maven configuration and source
COPY pom.xml .
COPY src ./src

# Build executable JAR
RUN mvn clean package -DskipTests

# Stage 2: Run application
FROM eclipse-temurin:23-jre

WORKDIR /app

# Copy JAR from build stage
COPY --from=build /app/target/hello-springboot-docker-1.0.0.jar hello-springboot-docker.jar

# Expose application port
EXPOSE 8080

# Start Spring Boot
ENTRYPOINT ["java", "-jar", "hello-springboot-docker.jar"]