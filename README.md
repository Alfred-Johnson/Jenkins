This repository contains my hands-on learning and implementation of Jenkins, starting with installation and configuration and progressing towards automated CI/CD pipelines.

The goal is to understand how Jenkins works, integrate it with DevOps tools such as Docker and GitHub, and gradually build real-world CI/CD workflows.

## Project 01: Jenkins Installation and Docker Integration on AWS EC2

In this project, I launched an Ubuntu EC2 instance on AWS, installed Jenkins, and configured Docker on the same instance.

The objective was to set up Jenkins, complete its initial configuration, and enable it to communicate with Docker for container-based pipeline execution.

### Technologies Used

- AWS EC2
- Ubuntu Linux
- Java 21
- Jenkins
- Docker
- Docker Pipeline Plugin

---

## 1. Launch an AWS EC2 Instance

First, I created an Ubuntu EC2 instance using the AWS Management Console.

![EC2 Instance](images/01-ec2-instance.png)

Steps:

- Navigate to AWS Console → EC2.
- Select Launch Instance.
- Choose Ubuntu Server as the AMI.
- Select an appropriate instance type.
- Configure a key pair for SSH access.
- Configure the security group.

### Security Group Configuration

The following inbound rules were configured:

| Type       | Port | Source |
| ---------- | ---- | ------ |
| SSH        | 22   | My IP  |
| Custom TCP | 8080 | My IP  |

Port 8080 is the default port used by the Jenkins web interface.

---

## 2. Install Java 21

Jenkins requires Java to run. I installed OpenJDK 21 on the Ubuntu EC2 instance.

Update the package repository:

```bash
sudo apt update
```

Install Java:

```bash
sudo apt install fontconfig openjdk-21-jre -y
```

Verify the installation:

```bash
java -version
```

---

## 3. Install Jenkins

I configured the official Jenkins Debian Stable repository to install Jenkins.

Create the keyrings directory:

```bash
sudo install -d -m 0755 /etc/apt/keyrings
```

Download the Jenkins repository signing key:

```bash
sudo wget -O /etc/apt/keyrings/jenkins-keyring.asc \
https://pkg.jenkins.io/debian-stable/jenkins.io-2026.key
```

Add the Jenkins repository:

```bash
echo "deb [signed-by=/etc/apt/keyrings/jenkins-keyring.asc] https://pkg.jenkins.io/debian-stable binary/" | sudo tee /etc/apt/sources.list.d/jenkins.list
```

Update package information and install Jenkins:

```bash
sudo apt update
sudo apt install jenkins -y
```

Check whether Jenkins is running:

```bash
sudo systemctl status jenkins
```

---

## 4. Access Jenkins Dashboard

After installation, I accessed Jenkins using the EC2 public IP address and port 8080.

```text
http://<EC2-PUBLIC-IP>:8080
```

### Unlock Jenkins

To retrieve the initial administrator password, run:

```bash
sudo cat /var/lib/jenkins/secrets/initialAdminPassword
```

Copy the password and enter it on the Jenkins setup page.

![Unlock Jenkins](images/02-unlock-jenkins.png)

### Install Suggested Plugins

After unlocking Jenkins, I selected **Install suggested plugins** to install the commonly used plugins.

![Install Suggested Plugins](images/03-install-suggested-plugins.png)

### Getting Started

Wait for Jenkins to complete the plugin installation and proceed through the initial setup.

![Getting Started](images/04-getting-started.png)

### Create the First Admin User

Next, I created the first administrator account to manage the Jenkins server.

![Create First Admin User](images/05-create-admin-user.png)

### Jenkins Is Ready

After completing the initial configuration, the Jenkins dashboard was ready to use.

![Jenkins Is Ready](images/06-jenkins-is-ready.png)

---

## 5. Install Docker Pipeline Plugin

To use Docker functionality in Jenkins pipelines, I installed the Docker Pipeline plugin.

Steps:

1. Open Manage Jenkins.
2. Navigate to Plugins.
3. Open Available plugins.
4. Search for Docker Pipeline.
5. Select the plugin and install it.

![Docker Pipeline Plugin](images/07-docker-pipeline-plugin.png)

---

## 6. Install Docker on the EC2 Instance

Docker was installed on the same Ubuntu EC2 instance where Jenkins was running.

Update package information:

```bash
sudo apt update
```

Install Docker:

```bash
sudo apt install docker.io -y
```

Verify Docker installation:

```bash
docker --version
```

Check the Docker service:

```bash
sudo systemctl status docker
```

Enable and start Docker:

```bash
sudo systemctl enable --now docker
```

---

## 7. Configure Docker Permissions for Jenkins

Jenkins runs using a dedicated Linux user named `jenkins`.

To allow Jenkins to execute Docker commands, I added the Jenkins user to the Docker group.

```bash
sudo usermod -aG docker jenkins
```

I also added the Ubuntu user to the Docker group:

```bash
sudo usermod -aG docker ubuntu
```

Restart Docker:

```bash
sudo systemctl restart docker
```

Verify Jenkins group membership:

```bash
id jenkins
```

Restart Jenkins to apply the updated group membership:

```bash
sudo systemctl restart jenkins
```

Verify Jenkins service:

```bash
sudo systemctl status jenkins
```

---

## 8. Verify Docker Access from Jenkins User

To verify Docker access, I executed the `hello-world` test container as the Jenkins user.

```bash
sudo -u jenkins -H docker run hello-world
```

Docker downloads the image if it is not already available and runs the container.

A successful execution displays:

```text
Hello from Docker!
```

This confirms that the Jenkins user can communicate with the Docker daemon.

---

## 9. Project Outcome

Successfully completed the initial Jenkins installation and Docker integration on AWS EC2.

The following tasks were completed:

- Created and configured an Ubuntu EC2 instance.
- Installed Java 21.
- Installed Jenkins and completed its initial setup.
- Configured Jenkins web access through port 8080.
- Installed the Docker Pipeline plugin.
- Installed Docker on the same EC2 instance.
- Configured Docker permissions for the Jenkins user.
- Verified Docker access using the `hello-world` container.

This setup provides the foundation for learning Jenkins Declarative Pipelines, GitHub integration, Docker-based pipeline execution, and end-to-end CI/CD automation.

### Security Considerations

- Restrict Jenkins access to trusted IP addresses.
- Avoid exposing the Jenkins dashboard publicly without appropriate security controls.
- Docker group membership provides privileges equivalent to root access on the host.
- Never store passwords, private keys or access tokens in GitHub repositories.

**Note:** This was a learning environment. The EC2 instance was terminated after completing the exercises to avoid ongoing AWS charges.
