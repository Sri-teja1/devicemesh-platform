# DeviceMesh Platform

**Cloud-native IoT fleet registry and telemetry API**

`Java 17` · `Spring Boot` · `Docker` · `Kubernetes` · `Prometheus`

[Overview](#overview) · [Architecture](#architecture) · [Local setup](#local-setup) · [Verification](#verification)

## Overview

DeviceMesh is a self-service registry and telemetry ingestion API for distributed edge and IoT fleets. It demonstrates device lifecycle management, telemetry ingestion, filtering and operational observability.

**Status:** Source and local/container deployment configuration available.

## Features

- Device registration, lookup, status updates, filtering and decommissioning
- Telemetry ingestion and history retrieval
- Resilience4j retries and centralized API exception handling
- Spring Boot Actuator, Micrometer and Prometheus metrics
- Docker multi-stage build and Kubernetes manifests with probes, autoscaling and resource limits

## Tech stack

| Layer | Technology |
| :--- | :--- |
| API | Java 17, Spring Boot 3 |
| Persistence | Spring Data JPA, H2 development database; PostgreSQL-ready |
| Reliability | Resilience4j, centralized API errors |
| Observability | Actuator, Micrometer, Prometheus |
| Infrastructure | Docker, Kubernetes |
| Verification | Maven, JUnit 5, Mockito, GitHub Actions |

## Architecture

```mermaid
flowchart LR
    A[Client or edge device] --> B[REST controllers]
    B --> C[Device and telemetry services]
    C --> D[Spring Data JPA repositories]
    D --> E[(H2 development database)]
    C -.-> F[Resilience4j retry]
    B -.-> G[Actuator and Prometheus]
```

HTTP handling, domain logic and persistence are separated. Retries address transient failures, while health probes and metrics support operations.

## Repository structure

```text
devicemesh-platform/
├── .github/workflows/  # CI automation
├── k8s/                # Kubernetes manifests
├── src/                # Application and tests
├── Dockerfile          # Container build
└── pom.xml             # Maven configuration
```

## Local setup

Requires Java 17 and Maven.

```bash
git clone https://github.com/Sri-teja1/devicemesh-platform.git
cd devicemesh-platform
mvn clean install
mvn spring-boot:run
```

Check http://localhost:8080/actuator/health.

## Configuration

The service listens on port 8080 by default. Local development uses H2; configure your production database, infrastructure and access controls before deployment.

### API

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| POST | `/api/v1/devices` | Register a device |
| GET | `/api/v1/devices/{id}` | Retrieve a device |
| GET | `/api/v1/devices?siteId=&status=` | List and filter |
| PATCH | `/api/v1/devices/{id}/status` | Update status |
| DELETE | `/api/v1/devices/{id}` | Decommission |
| POST | `/api/v1/devices/{id}/telemetry` | Ingest telemetry |
| GET | `/api/v1/devices/{id}/telemetry` | Retrieve history |
| GET | `/actuator/health` | Health check |
| GET | `/actuator/prometheus` | Metrics |

## Verification

```bash
mvn test
curl http://localhost:8080/actuator/health
```

Review [CI results](https://github.com/Sri-teja1/devicemesh-platform/actions) for build and test status.

## Deployment

Docker:

```bash
docker build -t devicemesh-platform:latest .
docker run -p 8080:8080 devicemesh-platform:latest
```

Kubernetes (ensure the configured container image is accessible to your cluster):

```bash
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/hpa.yaml
```

## Limitations

This is a portfolio engineering project. Production deployment requires authentication, authorization, a durable database and validation of infrastructure, scaling behavior and security.

---

**Developed by Sri Teja Kale** · [Portfolio](https://sri-teja1.github.io/portfolio/) · [LinkedIn](https://www.linkedin.com/in/sritejakale/)
