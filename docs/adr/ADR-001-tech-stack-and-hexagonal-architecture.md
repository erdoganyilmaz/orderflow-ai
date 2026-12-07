# ADR-001: Java 25 LTS, Spring Boot 4.2.0, and Hexagonal Architecture

- **Status:** Accepted
- **Date:** 2026-12-07

---

## Context
`orderflow-ai` is an event-driven order processing and AI operations backend combining cloud-native AWS/Kubernetes adapters, reliable Kafka messaging, and Spring AI RAG/MCP integration. The core business domain must remain testable, framework-independent, and strictly modular as external integrations grow.

## Decisions

### 1. Java 25 LTS over Java 27 (Non-LTS)
- **Decision:** Target **Java 25 LTS** (`<java.version>25</java.version>`).
- **Rationale:** Although Java 27 (Sept 2026) is available, it is a 6-month non-LTS feature release reaching End-of-Life in March 2027 (with the next LTS being Java 29 in Sept 2027). **Java 25 LTS** (Sept 2025) is the current enterprise production standard with multi-year vendor security support, full Docker/CI/Spring Cloud AWS/Spring AI ecosystem maturity, and all modern language and concurrency features (`record`s, sealed types, pattern matching, Virtual Threads, Scoped Values, Flexible Constructor Bodies).
- **Trade-Off:** Adopting Java 25 LTS prioritizes production stability, container base image support (`eclipse-temurin:25-jre`), and zero bytecode-tooling friction over short-lived runtime default changes in Java 27.

### 2. Spring Boot 4.2.0 with Modular Starters
- **Decision:** Use `spring-boot-starter-parent:4.2.0` with modular starters (`spring-boot-starter-webmvc`, `spring-boot-starter-webmvc-test`) rather than legacy Spring Boot 3.x monolithic starters (`spring-boot-starter-web`).
- **Rationale:** Spring Boot 4.x (Spring Framework 7.1, Jakarta EE 11) splits web/test starters to keep classpaths lean and deprecates `RestTemplate`/`TestRestTemplate` in favor of `RestClient` and `RestTestClient`.

### 3. Pure Java 25 Records & Constructor Injection
- **Decision:** Use native Java 25 `record`s and explicit constructor injection without Lombok in core modules.
- **Rationale:** Java 25 `record`s eliminate DTO and value-object boilerplate natively while avoiding annotation-processor coupling to internal `javac` AST APIs across JDK upgrades.

### 4. Hexagonal Architecture Enforced by ArchUnit `1.5.1`
- **Decision:** Organize code into `domain` (pure models/invariants), `application` (use-case ports & services), and `infrastructure` (Spring Web, JPA, AWS, Kafka, AI adapters), enforced automatically on every build by ArchUnit `1.5.1`.
- **Consequences:**
  - *Positive:* Domain logic compiles and unit-tests in milliseconds with zero Spring context; infrastructure adapters (e.g. LocalStack vs AWS, Ollama vs cloud LLMs) are swappable via ports.
  - *Negative:* Requires explicit mapping between domain models and JPA/REST DTOs; worth the modest boilerplate to guarantee long-term architectural isolation.
