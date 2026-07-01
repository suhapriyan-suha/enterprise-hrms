# Enterprise HRMS

Enterprise Human Resource Management System (HRMS).

## Project Structure

This project is organized as a multi-module repository:

- **`services/`**: Contains the individual microservices (e.g., employee-service, payroll-service, attendance-service).
- **`infrastructure/`**: Deployment, orchestration, and infrastructure-as-code files (e.g., Terraform, Kubernetes manifests).
- **`common/`**: Shared libraries, common utilities, and generic models used across multiple services.
- **`docs/`**: Project documentation, architectural decisions, and API specifications.
- **`docker/`**: Custom Dockerfiles, environment files, and Docker Compose configurations for local development.

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.8+
- Docker & Docker Compose
