# DORA Metrics Measurement System

## 1. Project Overview

The **DORA Metrics Measurement System** is a microservices-based application designed to collect publicly available software development workflow data from GitHub Actions and support the measurement of DevOps Research and Assessment (DORA) metrics.

The system aims to investigate the feasibility of using public GitHub data to measure software delivery performance and identify which metrics can be calculated directly, which require additional operational information, and which cannot be reliably calculated using public data alone.

## 2. Project Objectives

- Collect publicly available GitHub repository and workflow information.
- Store and manage repository data.
- Retrieve GitHub Actions workflow runs through the GitHub REST API.
- Provide calculation operations for selected DORA metrics.
- Record feasibility reports based on data availability and completeness.
- Demonstrate a microservices architecture using Spring Boot and Docker.

## 3. System Architecture

The application follows a Microservices Architecture in which each service has a specific responsibility.

The main infrastructure components are:

- **API Gateway:** Provides a single entry point for accessing application services.
- **Discovery Server:** Uses Eureka for service registration and discovery.
- **Configuration Server:** Provides centralized configuration management.

## 4. Microservices

### 4.1 Repository Service
Manages GitHub repository information, including repository URL, owner, name, visibility, and selection status.

### 4.2 Data Collection Service
Communicates with the GitHub REST API to retrieve workflow runs and stores the collected information.

### 4.3 DORA Measurement Service
Provides calculation operations for selected DORA metrics, including deployment frequency, change failure rate, mean time to restore, and lead time for changes.

### 4.4 Feasibility Reporting Service
Stores and retrieves feasibility reports describing data completeness and the feasibility status of DORA metrics.

## 5. Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Cloud 2025.0.0
- Spring Data JPA
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud Config Server
- H2 Database
- GitHub REST API
- Maven
- Docker Desktop
- Docker Compose
- Git and GitHub

## 6. Service Ports

| Component | Port |
|---|---:|
| API Gateway | 8084 |
| Config Server | 8888 |
| Discovery Server | 8761 |
| Repository Service | 8080 |
| Data Collection Service | 8081 |
| DORA Measurement Service | 8082 |
| Feasibility Reporting Service | 8083 |

## 7. API Endpoints

### Repository Service
- `GET /api/repositories`
- `GET /api/repositories/{id}`
- `POST /api/repositories`

### Data Collection Service
- `GET /api/workflows`
- `GET /api/workflows/{id}`
- `POST /api/workflows`
- `POST /api/workflows/collect/{repositoryId}`

### DORA Measurement Service
- `GET /api/calculations/deployment-frequency`
- `GET /api/calculations/change-failure-rate`
- `GET /api/calculations/mttr`
- `GET /api/calculations/lead-time`

### Feasibility Reporting Service
- `GET /api/reports`
- `GET /api/reports/{id}`

## 8. Inter-Service Communication

The services communicate through RESTful APIs.

For example, the Data Collection Service retrieves repository information from the Repository Service before requesting workflow run data from the GitHub REST API.

The API Gateway uses service discovery to route incoming requests to the appropriate microservice.

## 9. Docker Deployment

The project uses Docker Compose to build and run the microservices as separate containers.

To start the application, execute the following command from the project root directory:

```bash
docker compose up --build
```

To check the running containers:

```bash
docker compose ps
```

To stop the application:

```bash
docker compose down
```

## 10. Current Implementation and Testing

The current prototype has been implemented using Spring Boot microservices and Docker Compose.

The implementation includes:

- Repository creation and retrieval.
- Collection of GitHub Actions workflow runs.
- Storage of collected workflow data.
- DORA metric calculation endpoints.
- Feasibility report storage and retrieval.
- API Gateway routing to the Repository and Data Collection services.

A test repository (`spring-projects/spring-petclinic`) was used to verify repository retrieval and workflow data collection. The system successfully collected up to 100 workflow runs.

**Important:** GitHub Actions workflow runs are not necessarily production deployments. Therefore, the collected workflow data is not treated as direct evidence of deployment frequency or other production-level DORA measurements.

## 11. Limitations and Future Improvements

- Integrate reliable production deployment event data.
- Improve automated calculation using validated operational data.
- Expand repository sampling for empirical evaluation.
- Improve data completeness assessment.
- Add automated testing and monitoring.
- Enhance persistence and reporting capabilities.

## 12. Project Information

**Course:** Advanced Software Engineering (ICTS 6302)  
**Program:** Master’s Program in Information Technology  
**Student:** Mutaz Hassan Awad  
**Institution:** Islamic University of Gaza

## 13. Repository

[GitHub Repository – DORA Metrics Measurement System](https://github.com/MutazAwad2000/DORA-Metrics-Measurement-System)
