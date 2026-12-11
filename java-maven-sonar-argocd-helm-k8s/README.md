# End-to-End CI/CD Pipeline Using Jenkins, Maven, SonarQube, Docker, Kubernetes and Argo CD

This project demonstrates an end-to-end CI/CD workflow for a Java Spring Boot application using DevOps tools.

## Tools Used

- **GitHub** – Source code and deployment manifest management
- **Jenkins** – CI pipeline automation
- **Maven** – Application build and testing
- **SonarQube** – Code quality analysis
- **Docker** – Application containerization
- **Docker Hub** – Container image storage
- **Kubernetes (Minikube)** – Container orchestration
- **Argo CD** – GitOps-based continuous delivery

## CI/CD Workflow

1. Jenkins checks out the source code from GitHub.
2. Maven builds and tests the Spring Boot application.
3. SonarQube analyzes the code quality.
4. Docker builds the application image and pushes it to Docker Hub.
5. Jenkins updates the Docker image tag in the Kubernetes Deployment manifest and pushes the change to GitHub.
6. Argo CD detects the updated manifest and automatically synchronizes it with Kubernetes.
7. Kubernetes deploys the updated application.

## Architecture

- Jenkins runs on an AWS EC2 instance.
- Minikube and Argo CD run locally on a Windows machine using WSL2 and Ubuntu.
- GitHub acts as the source of truth for Kubernetes deployment configuration.
- Jenkins updates Git; Argo CD handles synchronization with Kubernetes.

## Project Structure

```text
java-maven-sonar-argocd-helm-k8s/
├── spring-boot-app/
│   ├── src/
│   ├── Dockerfile
│   ├── JenkinsFile
│   ├── pom.xml
│   └── README.md
└── README.md
```

## Result

Successfully implemented a CI/CD workflow in which Jenkins builds and publishes a versioned Docker image, updates the Kubernetes manifest in GitHub, and Argo CD automatically synchronizes the change to the Kubernetes cluster.

## Author

**Alfred Johnson**

GitHub: [Alfred-Johnson](https://github.com/Alfred-Johnson)
