# Java 25 runtime for Spring Boot application
FROM eclipse-temurin:25-jre

WORKDIR /opt/app

# Copy the Maven-built JAR file
COPY target/spring-boot-web.jar app.jar

# Spring Boot application port
EXPOSE 8080

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]
