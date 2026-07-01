# Project Setup & Technology Stack Guide

This document provides a summary of the current project state, the architectural decisions, technologies chosen, and instructions on how to build and run the system.

## Project Overview

**Enterprise HRMS** is an enterprise-grade Human Resource Management System built using a Spring Boot microservice architecture. 

Currently, the workspace contains the initial directory layout and the first core microservice: **`employee-service`**.

---

## Directory Structure

```text
enterprise-hrms/
│
├── services/
│   └── employee-service/       # Employee management microservice
│
├── infrastructure/             # Cloud/Infrastructure configurations (Terraform, K8s)
├── common/                     # Shared Java libraries and utilities
├── docs/                       # Project documentation
├── docker/                     # Dockerfiles & docker-compose manifests
│
├── pom.xml                     # Parent Maven Project Object Model (POM)
└── README.md                   # Main project README
```

---

## Technology Stack

The project currently leverages the following technologies and frameworks:

* **Java 21 (LTS)**: The language version configured for the compiler to leverage modern features like Pattern Matching, Record Patterns, and Virtual Threads.
* **Spring Boot 3.5.4**: The underlying application framework providing ready-to-run configurations and starters.
* **Maven 3.8+**: The software project management and build automation tool.
* **Spring Web**: Used for RESTful API construction.
* **Spring Data JPA**: For database access using Hibernate as the JPA provider.
* **PostgreSQL (Driver)**: The chosen database driver for production and staging storage.
* **Spring Validation**: For request/DTO parameter validation.
* **Lombok**: To eliminate boilerplate Java code (getters, setters, constructors).
* **Spring Boot Actuator**: Provides built-in endpoints for monitoring, metrics, and application health checks.
* **Spring Boot DevTools**: Enables automatic restarts and live reload capability during development.

---

## How to Build the Project

### Prerequisites
- JDK 21 installed.
- Apache Maven (3.8+) installed.
- Ensure your environment path points to JDK 21 so that compiling with release version 21 is supported.

### Compiling & Testing
To compile the multi-module project, run the following command from the root directory:
```bash
mvn clean compile
```

To run all unit tests in the project:
```bash
mvn clean test
```

To pack all modules into executable JARs:
```bash
mvn clean package
```
