# Order Management Platform

A Production‑ready Order Management Microservice built using **Java, Spring Boot, PostgreSQL, Docker, AWS, and Terraform**.
This project is designed to demonstrate **real‑world backend + DevOps engineering practices**, progressing from local development to cloud‑native, automated deployments.

---

## 📌 Project Objective

The goal of this project is to:

* Build a clean, modular Spring Boot microservice
* Containerize the application for consistency
* Orchestrate multi‑container setups
* Deploy to AWS using Infrastructure as Code
* Automate build and deployment pipelines

This repository represents how modern backend systems are actually built in production environments.

---

# 🔹 PHASE 1 – Spring Boot Application Development

## Purpose

Establish a strong backend foundation with a clean architecture and working business logic before introducing DevOps tools.

## What Was Done

* Created a Spring Boot microservice using Maven
* Implemented REST APIs for Order Management
* Designed layered architecture:

  * Controller layer (REST endpoints)
  * Service layer (business logic)
  * Repository layer (data access)
* Integrated PostgreSQL using Spring Data JPA
* Configured Hibernate ORM
* Enabled Spring Boot Actuator for monitoring

## Key Technologies

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven

## Outcome

The application runs locally using:

```
mvn spring-boot:run
```

At this stage:

* The application works
* APIs respond correctly
* Database persistence is verified

---

# 🔹 PHASE 2 – Docker & Containerization

## Purpose

Eliminate "works on my machine" problems and standardize the runtime environment.

## Dockerfile

A Dockerfile was created to define:

* Base Java runtime (OpenJDK 21)
* Application JAR packaging
* Container startup command

### Responsibilities of Dockerfile

* Build a Docker image
* Define application runtime environment
* Expose application port

## Docker Image

* Built using `docker build`
* Immutable and reusable
* Represents the packaged application

## Docker Container

* Running instance of the image
* Executes the Spring Boot application
* Isolated filesystem and network

## Key Learning

* Dockerfile ≠ running app
* Image ≠ container
* Containers are ephemeral

---

# 🔹 PHASE 3 – Docker Compose (Multi‑Container Setup)

## Purpose

Run application and database as separate containers while allowing them to communicate reliably.

## docker-compose.yml

Defined multiple services:

### Services

order-app – Spring Boot application container
postgres – PostgreSQL database container

### Networking

* Docker Compose creates a private bridge network
* Containers communicate using service names

Example:

```
jdbc:postgresql://postgres:5432/order_service_db
```

### Volumes

* PostgreSQL data stored using Docker volumes
* Data persists even if containers are removed

## Execution

```
docker compose up --build -d
```

## Outcome

* Application and database start together
* Correct startup order
* Reliable inter‑container communication

---

# 🔹 PHASE 4 – AWS Cloud Deployment

## Purpose

Move from local containers to a cloud‑hosted, scalable environment.

## Planned AWS Components

* EC2 instances for application runtime
* Application Load Balancer (ALB)
* Auto Scaling Group
* RDS PostgreSQL
* Security Groups
* IAM Roles

## Architecture Goals

* High availability
* Secure networking
* Environment isolation
* Cloud‑native deployment

## Outcome

The application will be accessible publicly via AWS infrastructure.

---

# 🔹 PHASE 5 – Terraform (Infrastructure as Code)

## Purpose

Provision AWS infrastructure without manual configuration.

## What Terraform Will Manage

* EC2 instances
* Load balancer
* Security groups
* RDS database
* IAM roles and policies

## Benefits

* Version‑controlled infrastructure
* Reproducible environments
* Safe updates and rollbacks

## Outcome

Entire AWS infrastructure can be created using:

```
terraform init
terraform apply
```

---

# 🔹 PHASE 6 – CI/CD & Production Readiness

## Purpose

Automate build, test, and deployment processes.

## CI/CD Pipeline

* Source: GitHub
* Build: Maven + Docker
* Deploy: AWS (Blue‑Green strategy)

## Production Enhancements

* Health checks
* Actuator monitoring
* Zero‑downtime deployments
* Rollback strategy
* Secrets management
* Logging and observability

## Outcome

fully automated, production‑grade microservice platform.

---

# 🚀 Final Architecture Flow

Spring Boot App
→ Docker Image
→ Docker Compose
→ AWS Infrastructure
→ Terraform Provisioning
→ CI/CD Automation
→ Production Deployment

---

## 👤 Author

Subham Padhi
Aspiring Backend & DevOps Engineer

This project demonstrates real‑world backend engineering, DevOps workflows, and cloud‑native system design.
