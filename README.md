# `orderflow-ai` — Event-Driven Order & AI Ops Engine

[![Orderflow CI](https://img.shields.io/badge/CI-GitHub_Actions-2088FF?logo=github-actions&logoColor=white)](.github/workflows/ci.yml)
[![Java 25 LTS](https://img.shields.io/badge/Java-25_LTS-ED8B00?logo=openjdk&logoColor=white)](docs/adr/ADR-001-tech-stack-and-hexagonal-architecture.md)
[![Spring Boot 4.2.0](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)](pom.xml)
[![Architecture](https://img.shields.io/badge/Architecture-Hexagonal_%2B_ArchUnit-blueviolet)](src/test/java/com/orderflow/architecture/HexagonalArchitectureTest.java)

An event-driven order processing and automated incident-triage backend built on **Java 25 LTS**, **Spring Boot 4.2**, **Hexagonal Architecture**, **AWS (LocalStack) & Kubernetes**, **Apache Kafka (Transactional Outbox, Idempotency, DLT)**, **Testcontainers**, **OpenTelemetry**, and **Spring AI 2.x RAG + MCP Server**.

---

## Architecture

```mermaid
flowchart LR
    Client[REST Client / MCP Client] --> Web[Infrastructure: Web / MCP Adapters]
    Web --> App[Application: Use Cases & Ports]
    App --> Domain[Domain: Pure Java 25 Records & Invariants]
    App --> OutPorts[Outbound Ports]
    OutPorts --> PG[(PostgreSQL + pgvector)]
    OutPorts --> AWS[Spring Cloud AWS / LocalStack S3 & SQS]
    OutPorts --> Kafka[Apache Kafka: Outbox & DLT]
    OutPorts --> AI[Spring AI 2.x RAG / Ollama]
```

Boundaries between `domain`, `application`, and `infrastructure` are enforced automatically on every build by [HexagonalArchitectureTest](src/test/java/com/orderflow/architecture/HexagonalArchitectureTest.java).

---

## Tech Stack

| Layer | Technology | Status |
|---|---|---|
| Runtime | **Java 25 LTS** ([ADR-001](docs/adr/ADR-001-tech-stack-and-hexagonal-architecture.md)) | Active |
| Framework | **Spring Boot 4.2.0** (`spring-boot-starter-webmvc`, `actuator`, `validation`) | Active |
| Architecture Guard | **ArchUnit 1.5.1** | Active |
| Persistence | PostgreSQL 17 + `pgvector` + Flyway | Planned |
| Cloud & Containers | Docker, LocalStack, Spring Cloud AWS 4.x (S3, SQS, Secrets), Kubernetes | Planned |
| Messaging & Quality | Apache Kafka (Outbox, Idempotency, DLT), Testcontainers, Micrometer/OTel | Planned |
| Concurrency & AI Ops | Virtual Threads, Spring AI 2.x RAG (`pgvector`), MCP Server | Planned |

---

## Quickstart (Local)

### Prerequisites
- **JDK 25+**
- **Maven 3.9+**

### Run Build, Unit, WebMvc & ArchUnit Tests
```bash
mvn -B clean verify
```

### Run Application Locally
```bash
mvn spring-boot:run
curl http://localhost:8080/api/v1/system/info
```

---

## Architecture Decision Records
- [ADR-001: Java 25 LTS, Spring Boot 4.2.0, and Hexagonal Architecture](docs/adr/ADR-001-tech-stack-and-hexagonal-architecture.md)
