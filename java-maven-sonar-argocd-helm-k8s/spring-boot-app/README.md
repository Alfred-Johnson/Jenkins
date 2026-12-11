# Spring Boot Application – CI/CD Pipeline

This is a Java Spring Boot web application used to practise an end-to-end DevOps CI/CD workflow.

## Project Overview

A simple Spring Boot web application built using Maven. It uses MVC architecture and Thymeleaf to display a dynamic homepage.

The application is built, tested, analyzed, containerized, and deployed using Jenkins, SonarQube, Docker, Kubernetes, and Argo CD.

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

Open:

```text
http://localhost:8080
```

## CI/CD Workflow

1. Jenkins checks out the application source code from GitHub.
2. Maven builds and tests the application.
3. SonarQube performs code quality analysis.
4. Docker builds the application image using the Dockerfile.
5. Jenkins pushes the versioned image to Docker Hub.
6. Jenkins updates the image tag in the Kubernetes Deployment manifest and pushes the change to GitHub.
7. Argo CD detects the Git change and automatically syncs it to the Kubernetes cluster.
8. Kubernetes deploys the updated application.

## Author

**Alfred Johnson**

GitHub: [Alfred-Johnson](https://github.com/Alfred-Johnson)

This project documents my hands-on learning and implementation of DevOps tools and CI/CD practices.
