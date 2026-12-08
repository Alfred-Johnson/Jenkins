# Spring Boot Application – CI/CD Pipeline

This project is part of my hands-on DevOps learning journey. I'm using a Java Spring Boot application to understand how applications are built, tested, containerized, and deployed using different DevOps tools.

## Project Overview

This is a simple Spring Boot web application built using Maven. It uses the MVC architecture and Thymeleaf to display a dynamic homepage.

The application has a simple interface with information about the project and the technologies involved.

## Technologies Used

- Java 25
- Spring Boot 4.2.0
- Apache Maven 3.10.2
- Thymeleaf
- HTML and CSS

## Project Structure

```text
spring-boot-app/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/alfred/
│       │       └── StartApplication.java
│       └── resources/
│           ├── static/
│           │   ├── css/
│           │   └── js/
│           └── templates/
│               └── index.html
├── Dockerfile
├── JenkinsFile
├── pom.xml
└── README.md
```

## Run the Application Locally

### 1. Clone the repository

```bash
git clone https://github.com/Alfred-Johnson/Jenkins.git
```

### 2. Navigate to the application directory

```bash
cd Jenkins/java-maven-sonar-argocd-helm-k8s/spring-boot-app
```

### 3. Build the application

```bash
mvn clean package
```

This compiles the source code, runs the tests, and generates the executable JAR file inside the `target` directory.

### 4. Run the application

```bash
java -jar target/spring-boot-web.jar
```

### 5. Access the application

Open the following URL in your browser:

```text
http://localhost:8080
```

## Project Progress

This project will gradually cover:

- Building Java applications using Maven
- Continuous Integration using Jenkins
- Code quality analysis using SonarQube
- Containerization using Docker
- Application deployment using Kubernetes
- Package management using Helm
- Continuous Delivery using Argo CD

## Author

**Alfred Johnson**

GitHub: [Alfred-Johnson](https://github.com/Alfred-Johnson)

This repository documents my practical implementation, experiments, and learning as I work through the DevOps toolchain.