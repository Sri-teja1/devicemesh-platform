# DeviceMesh Platform

A self-service device registry and telemetry ingestion API for distributed fleets of edge/IoT devices, built to reflect the platform engineering practices used to operate cloud-native retail infrastructure: containerized deployment, Kubernetes orchestration, observability, resilience, and automated CI/CD.

## Why this project

This was built to demonstrate hands-on experience with the concepts required for platform/cloud engineering roles:

- **Distributed systems & APIs** - RESTful service for registering devices, tracking status across sites, and ingesting telemetry at scale
- **Containers & Kubernetes** - Dockerized with a multi-stage build; deployed via Kubernetes Deployment, Service, ConfigMap, and HPA manifests with liveness/readiness probes and resource limits
- **Observability** - Spring Boot Actuator + Micrometer exposing Prometheus-scrapeable metrics (`/actuator/prometheus`), structured logging, and health probes
- **Reliability** - Resilience4j retry policy on the telemetry ingestion path; centralized exception handling with consistent API error responses
- **CI/CD** - GitHub Actions pipeline that builds, tests, and produces a Docker image on every push
- **Data layer** - Spring Data JPA with indexed queries for device and telemetry lookups

## Architecture

```
Client / Edge Device
        |
        v
  DeviceController / TelemetryController  (REST API)
        |
        v
  DeviceService / TelemetryService         (business logic, retry policy)
        |
        v
  DeviceRepository / TelemetryRepository   (Spring Data JPA)
        |
        v
  H2 (dev) / PostgreSQL-ready (prod)

Cross-cutting: Actuator health/metrics, Prometheus scrape endpoint,
GlobalExceptionHandler, Kubernetes probes
```

## API

| Method | Endpoint                              | Description                       |
|--------|----------------------------------------|------------------------------------|
| POST   | `/api/v1/devices`                      | Register a new device              |
| GET    | `/api/v1/devices/{id}`                 | Get a device by id                 |
| GET    | `/api/v1/devices?siteId=&status=`      | List devices, filterable           |
| PATCH  | `/api/v1/devices/{id}/status`          | Update device status               |
| DELETE | `/api/v1/devices/{id}`                 | Decommission a device              |
| POST   | `/api/v1/devices/{id}/telemetry`       | Ingest a telemetry reading         |
| GET    | `/api/v1/devices/{id}/telemetry`       | Get telemetry history for a device |
| GET    | `/actuator/health`                     | Liveness/readiness health          |
| GET    | `/actuator/prometheus`                 | Prometheus metrics                 |

## Running locally

```bash
mvn clean install
mvn spring-boot:run
```

## Running with Docker

```bash
docker build -t devicemesh-platform:latest .
docker run -p 8080:8080 devicemesh-platform:latest
```

## Deploying to Kubernetes

```bash
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl apply -f k8s/hpa.yaml
```

## Tech stack

Java 17, Spring Boot 3, Spring Data JPA, Resilience4j, Micrometer/Prometheus, H2, Docker, Kubernetes, GitHub Actions, JUnit 5, Mockito.
