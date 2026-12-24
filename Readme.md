# DBP-V2.0 — Digital Banking Platform

**A Microservices-Based Banking Management Platform built with Java and Spring Boot.**

DBP-V2.0 is a backend-focused software engineering project designed to explore microservices architecture, distributed systems, event-driven communication, and secure API development.

The platform simulates core banking operations through independently maintainable services, integrating modern technologies and established backend development practices.

**Project Status:** 🚧 Active Development  
**Project Type:** Educational & Portfolio Project  
**Primary Focus:** Java Backend Development · Spring Boot · Microservices

## 🆕 Current Development Status

The latest implementation includes the following features and infrastructure:

- **Advisor management:** The BackOffice Service can list, retrieve, and create advisors through `/api/advisor/**`. Advisor records use UUIDs and include advisor type, role, customer range, and contact information.
- **Advisor synchronization:** Customer Service and BackOffice Service reconcile advisor IDs asynchronously through Kafka (`advisor.reconciliation` and `advisor.missing`).
- **Automatic customer assignment:** Customers are assigned to a matching advisor when they are retrieved. Wealth customers with an account balance of at least `500,000` are assigned to `WealthManager` advisors; existing suitable assignments are preserved.
- **Credit process lifecycle:** Credit processes can be created, listed, updated, and closed. Closing a process archives it as a `ClosedCreditProcess` before removing it from the list of open processes.
- **Credit notifications:** Approved credit processes are periodically published to Kafka on the `credit_Request` topic for downstream notification processing.
- **Mailbox management:** The BackOffice Service provides CRUD operations for mailbox entries.
- **Compliance processing:** Transactions are consumed from Kafka and checked for compliance. High-value or foreign transactions can trigger customer notification events.
- **Document processing:** Customer authentication can use OCR data extracted through the OCRmyPDF service.
- **AWS S3 preparation:** The BackOffice Service now provides an AWS SDK S3 client with a configurable region (`AWS_REGION`, default `eu-central-1`) for document storage integrations.
- **Continuous integration:** GitHub Actions validates pull-request branch rules, runs Maven verification for all services, builds service Docker images, validates Docker Compose, and publishes test reports.

The project is still under active development. Some integrations and production hardening remain work in progress.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 25, Spring Boot, Spring Data JPA, Hibernate |
| Architecture | Microservices, REST APIs, Event-Driven Architecture |
| Communication | Spring WebClient, Apache Kafka |
| Security | Spring Security, Keycloak, OAuth 2.0, JWT |
| Database | PostgreSQL |
| Caching | Redis |
| Service Discovery | HashiCorp Consul |
| Infrastructure | Docker, Docker Compose |
| Testing | JUnit 5, Mockito, Testcontainers |
| API Documentation | OpenAPI, Swagger UI |
| Build Tools | Maven |
| Additional Services | Elasticsearch, OCRmyPDF, MailHog |

> **Note:** This project is under active development. Some technologies and features are being integrated incrementally.

## 🏗️ System Architecture

DBP-V2.0 follows a microservice-oriented architecture, separating business responsibilities into independently maintainable backend services.

The architecture emphasizes:

- **Separation of Concerns:** Each microservice handles a clearly defined business domain.
- **Independent Services:** Services can be developed, tested, and maintained separately.
- **Event-Driven Communication:** Apache Kafka enables asynchronous communication between services.
- **Synchronous Communication:** REST APIs and Spring WebClient support direct service-to-service interactions.
- **Centralized Security:** Keycloak provides identity and access management.
- **Service Discovery:** Consul enables dynamic service registration and discovery.
- **Distributed Data Management:** Each microservice maintains its own PostgreSQL database.

### Microservices Overview

| Microservice | Responsibility | Port |
|---|---|---|
| API Gateway | Public entry point for all application API requests | 8000 |
| User Service | Internal user management service | 8081 |
| Customer Service | Internal customer information service | 8082 |
| BackOffice Service | Internal banking administration service | 8083 |

All three internal services are exposed through the API Gateway on port `8000`; their individual ports are mainly used for local development and direct service testing.

### Infrastructure Components

| Component | Purpose |
|---|---|
| PostgreSQL | Persistent relational data storage |
| Apache Kafka | Asynchronous event-driven communication |
| Redis | Caching and performance optimization |
| Keycloak | Authentication, authorization, and identity management |
| HashiCorp Consul | Service registration and discovery |
| Docker Compose | Local container orchestration |
| Elasticsearch | Search and indexing infrastructure |
| OCRmyPDF | OCR processing for uploaded documents |
| MailHog | Local SMTP testing and mail inspection |

## 📁 Project Structure

```text
DBP-V2.0/
│
├── User-Service/
│   └── ...
│
├── API-Gateway/
│   └── ...
│
├── Customer-Service/
│   └── ...
│
├── BackOffice-Service/
│   └── ...
│
├── Documentation/
│   └── architecture-diagram.jpeg
│
├── .github/workflows/ci.yml
│
├── compose.yml
├── PROJECT_CONTEXT.md
└── README.md
```

Each microservice is organized as an independent Spring Boot application with its own business logic, configuration, and persistence layer.

## 🚀 Getting Started

### Prerequisites

Ensure the following tools are installed:

- Java 25
- Docker and Docker Compose
- Git
- Maven or the included Maven Wrapper

### 1. Clone the Repository

```bash
git clone https://github.com/MatteoGrado/DBP-V2.0.git
cd DBP-V2.0
```

### 2. Configure Environment Variables

Create a `.env` file in the project root.

Configure the required environment variables referenced in `compose.yml`, including:

- PostgreSQL database credentials
- Keycloak configuration
- Kafka configuration
- Service URLs and application-specific settings

> **Security Notice:** Never commit passwords, client secrets, access tokens, or other sensitive credentials to version control.

### 3. Start the Application

Validate the Docker Compose configuration:

```bash
docker compose config
```

Build and start the services:

```bash
docker compose up --build -d
```

Check the running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs -f
```

Stop the application:

```bash
docker compose down
```

### 4. Local Service Endpoints

| Service | Local URL |
|---|---|
| All application APIs | http://localhost:8000 |
| Consul UI | http://localhost:8500 |

Successful startup requires valid environment configuration and available infrastructure dependencies.

## 📖 API Documentation

REST APIs are documented using OpenAPI and Swagger UI, providing interactive documentation for available endpoints.

Swagger UI allows developers to:

- Explore available REST endpoints
- Inspect request and response models
- Review HTTP methods and status codes
- Understand endpoint authentication requirements
- Execute API requests during development

For services with Springdoc Swagger UI enabled, documentation is typically available at:

```text
http://localhost:<service-port>/swagger-ui/index.html
```

Actual endpoint availability depends on the current service configuration.

### Important API Routes

The API Gateway forwards the following route groups:

| Route group | Target service | Examples |
|---|---|---|
| `/api/v1/user/**` | User Service | User and authentication operations |
| `/api/v1/customer/**` | Customer Service | Customer management and OCR-based authentication |
| `/api/backoffice/**` | BackOffice Service | Customer overview and credit creation |
| `/api/advisor/**` | BackOffice Service | Advisor list, lookup, and creation |
| `/api/compliance/**` | BackOffice Service | Transaction and compliance operations |
| `/api/mailbox/**` | BackOffice Service | Mailbox CRUD operations |

Credit-process operations are available through `/api/v1/credit/**`, including listing, updating, and closing a process.

## 🧪 Testing Strategy

DBP-V2.0 uses automated testing to validate application behavior, business logic, and infrastructure integration.

| Framework | Purpose |
|---|---|
| JUnit 5 | Unit and integration testing |
| Mockito | Mocking service dependencies |
| Testcontainers | Integration testing with containerized infrastructure |

### Run Tests

Navigate to a microservice directory:

```bash
cd User-Service
```

Execute the test suite:

```bash
./mvnw test
```

### Testing Objectives

- Validate service-layer business logic
- Verify expected application behavior
- Test database persistence and repository operations
- Verify interactions between application components
- Improve reliability and maintainability

Integration test coverage is being expanded as development progresses.

### Continuous Integration

The GitHub Actions pipeline runs for pushes to `main` and `Development`, pull requests, and manual workflow dispatches. It currently:

- enforces that only `Development` can be merged into `main`;
- runs `mvn verify` for User, Customer, and BackOffice Service;
- builds Docker images for all three services; and
- validates the Docker Compose configuration.

## 🔐 Security Architecture

DBP-V2.0 incorporates Spring Security and Keycloak to explore centralized authentication and authorization in a distributed environment.

### Security Technologies

- **Spring Security:** Application-level security and request authorization
- **Keycloak:** Centralized identity and access management
- **OAuth 2.0:** Authorization framework
- **JWT:** Token-based authentication
- **Role-Based Access Control (RBAC):** Restricting access based on assigned roles

The security architecture is designed to separate identity management from individual business services.

> **Disclaimer:** DBP-V2.0 is an educational project and is not intended for production banking operations or the processing of real financial transactions.

## 🗺️ Development Roadmap

The following improvements are planned as the platform evolves:

- [x] Add advisor management and cross-service advisor synchronization
- [x] Add credit-process update and archive lifecycle
- [x] Add API Gateway routing for the application services
- [x] Establish CI checks for tests, Docker builds, and Compose validation
- [ ] Expand banking account and transaction management
- [ ] Improve Kafka-based asynchronous event processing
- [ ] Extend integration test coverage with Testcontainers
- [ ] Introduce version-controlled database migrations
- [ ] Implement monitoring and observability
- [ ] Strengthen production-oriented security configuration
- [ ] Expand CI/CD and deployment automation
- [ ] Improve resilience and fault tolerance between services

The roadmap will evolve as new architectural and technical requirements are introduced.

## 🎯 Project Objectives

This project serves as a practical environment for strengthening skills in:

- Java and Spring Boot backend development
- Microservices and distributed system architecture
- RESTful API design and service integration
- Event-driven architecture with Apache Kafka
- Authentication and authorization using OAuth 2.0 and JWT
- Relational database design and persistence
- Containerized application development
- Automated testing and software quality
- Modern DevOps and deployment practices

## 👨‍💻 Author

**Matteo Grado**  
Java Backend Developer | Spring Boot | Microservices

Focused on developing maintainable, scalable backend applications and continuously expanding expertise in distributed systems, cloud infrastructure, and modern software engineering.

**LinkedIn:** https://www.linkedin.com/in/matteo-grado-a09481216
**GitHub:** https://github.com/MatteoGrado  
**Repository:** https://github.com/MatteoGrado/DBP-V2.0

---

**DBP-V2.0 — Digital Banking Platform**  
*Built for learning, experimentation, and continuous improvement.*
