# Use official Java 21 runtime
FROM eclipse-temurin:21-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy Maven wrapper and pom.xml first for caching
COPY mvnw pom.xml ./
COPY .mvn .mvn

# Copy source code
COPY src src

# Build the Spring Boot application
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Copy the built JAR to root
RUN cp target/Employee-0.0.1-SNAPSHOT.jar employee.jar

# Expose the port
EXPOSE 8080

# Start the app
ENTRYPOINT ["java", "-jar", "employee.jar"]
