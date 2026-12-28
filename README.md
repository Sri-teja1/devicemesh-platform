<div align="center">

<img src="https://github.com/Sri-teja1/Sri-teja1/raw/refs/heads/main/devicemesh-preview.svg" width="78%" alt="DeviceMesh Platform — Cloud-native IoT fleet registry and telemetry ingestion API"/>

[![Java 17](https://img.shields.io/badge/Java-17-6D28D9?style=flat-square)](pom.xml)
[![Spring Boot 3](https://img.shields.io/badge/Spring_Boot-3-1A1B2E?style=flat-square)](pom.xml)
![Docker](https://img.shields.io/badge/Docker-Containers-0E7490?style=flat-square)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Orchestration-6D28D9?style=flat-square)

[Overview](#overview) · [Architecture](#architecture) · [API](#api) · [Getting started](#getting-started) · [Deployment](#deployment)

</div>

---

## Overview

DeviceMesh is a self-service registry and telemetry ingestion API for distributed fleets of edge and IoT devices. It demonstrates how a cloud-native service can register devices, track their status across sites, ingest telemetry, and expose operational health signals.

## Key features

| Capability | Implementation |
| --- | --- |
| Device management | REST endpoints for registration, status updates, filtering and decommissioning |
| Telemetry | Ingestion and history retrieval for each device |
| Reliability | Resilience4j retries and centralized API exception handling |
| Observability | Spring Boot Actuator, Micrometer, Prometheus metrics and structured logging |
| Deployment | Multi-stage Docker build; Kubernetes Deployment, Service, ConfigMap, HPA, probes and resource limits |
| Automation | GitHub Actions build, test and Docker image pipeline |

## Architecture

```mermaid
flowchart TD
    A["Client / edge device"] --> B["REST API controllers"]
    B --> C["Device & telemetry services"]
    C --> D["Spring Data JPA repositories"]
    D --> E["H2 (dev) / PostgreSQL-ready (prod)"]
    C -.-> F["Resilience4j retry"]
    B -.-> G["Actuator / Prometheus"]
```

The service separates HTTP handling, business logic and persistence. Health probes and metrics support Kubernetes operations, while a retry policy protects telemetry ingestion against transient failures.

## Tech stack

| Layer | Tools |
| --- | --- |
| Backend | Java 17, Spring Boot 3, Spring Data JPA |
| Database | H2 for development; PostgreSQL-ready |
| Reliability & monitoring | Resilience4j, Micrometer, Prometheus, Actuator |
| Infrastructure | Docker, Kubernetes |
| Build & testing | Maven, GitHub Actions, JUnit 5, Mockito |

## API

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/api/v1/devices` | Register a device |
| GET | `/api/v1/devices/{id}` | Get a device by ID |
| GET | `/api/v1/devices?siteId=&status=` | List and filter devices |
| PATCH | `/api/v1/devices/{id}/status` | Update device status |
| DELETE | `/api/v1/devices/{id}` | Decommission a device |
| POST | `/api/v1/devices/{id}/telemetry` | Ingest telemetry |
| GET | `/api/v1/devices/{id}/telemetry` | Get telemetry history |
| GET | `/actuator/health` | Health check |
| GET | `/actuator/prometheus` | Prometheus metrics |

## Getting started

**Prerequisites:** Java 17 and Maven.

```bash
git clone https://github.com/Sri-teja1/devicemesh-platform.git
cd devicemesh-platform
mvn clean install
mvn spring-boot:run
```

The application listens on port 8080 by default. Check its health:

```bash
curl http://localhost:8080/actuator/health
```

## Project structure

```text
devicemesh-platform/
├── .github/workflows/   # CI automation
├── k8s/                 # Kubernetes manifests
├── src/                 # Application source and tests
├── Dockerfile           # Container build
└── pom.xml              # Maven configuration
```

## Deployment

**Docker**

```bash
docker build -t devicemesh-platform:latest .
docker run -p 8080:8080 devicemesh-platform:latest
```

**Kubernetes**

```bash
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/hpa.yaml
```

## Testing

```bash
mvn test
```

---

<div align="center">

**Sri Teja Kale** · [GitHub](https://github.com/Sri-teja1) · [LinkedIn](https://www.linkedin.com/in/sritejakale/)

</div>
