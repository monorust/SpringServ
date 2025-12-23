# SpringServ

This is a microservices-based application for an insurance agency to manage clients, policies, contracts, claims, and payments. Each domain is implemented as a separate Spring Boot service, allowing independent development and deployment.

## Tech Stack

* **Java 21**, **Spring Boot**
* **Spring Cloud** (api Gateway, eureka Discovery, config Server, openFeign)
* **Apache Kafka** (Messaging, async communication between services)
* **PostgreSQL** (dedicated database per service)
* **Zipkin** (distributed Tracing)
* **Keycloak** (authentication & authorization)
* **Docker** (for containerized deployments)

## Architecture

![Microservices Diagram](./diagrams/architecture.png)

## Services

This project includes the following microservices:

1. **eureka-server** – Service registration/discovery
2. **config-server** – Centralized configuration management
3. **api-gateway** – Single entry point / routing / load balancing
4. **auth-service (Keycloak)** – Identity and access management
5. **client-service** – Manages client information and insured parties
6. **policy-service** – Manages insurance policies, including issuance and updates
7. **contract-service** – Manages contract agreements and binds policies
8. **claim-service** – Manages insurance claims from reporting to resolution
9. **payment-service** – Handles insurance payments
10. **notification-service** – Asynchronous notifications (via Kafka)

### Infrastructure

The project ships with a `docker-compose.yml` that provisions all required infrastructure services:

1. **Postgres** – Dedicated database per microservice
2. **Zookeeper** – Coordination service for Kafka
3. **Kafka** – Messaging backbone
4. **MailDev** – SMTP server and web client for email testing
5. **Zipkin** – Distributed tracing
6. **Keycloak** – Identity and access management (authentication & authorization)

## Prerequisites

* JDK 21+
* Docker & Docker Compose

## Build & Setup

Follow these steps to set up the full environment and build the services:

### 1. Start Infrastructure

Ensure Docker is running, then start all infrastructure containers:

```bash
docker compose up
```

Wait until all containers are healthy.

### 2. Build the Services

1. **config-server**

```bash
cd ./services/config-server
./mvnw clean install -DskipTests
```

2. **eureka-server**

```bash
cd ./services/eureka-server
./mvnw clean install -DskipTests
```

3. **core business services** (can be built in any order after eureka/config):

   * client-service
   * policy-service
   * contract-service
   * claim-service
   * payment-service
   * notification-service

Example:

```bash
cd ./services/service-name
./mvnw clean install -DskipTests
```

4. **api-gateway**

```bash
cd ./services/api-gateway
./mvnw clean install -DskipTests
```

After this process, each service will have its JAR in the `target/` directory.

## Run Locally

Start services on distinct ports. Example layout:

* eureka-service → **8761**
* config-service → **8888**
* api-gateway → **8222**
* client-service → **8081**
* policy-service → **8085**
* contract-service → **8082**
* claim-service → **8086**
* payment-service → **8083**
* notification-service → **8084**

### Recommended start order

1) `config-server` → 2) `eureka-server` → 3) domain services (`client`, `policy`, `contract`, `claim`, `payment`, `notification`) → 4) `api-gateway`

### Commands (Maven build layout)

```bash
# 1) Config Server
java -jar services/config-server/target/config-server-0.0.1-SNAPSHOT.jar --server.port=8888

# 2) Eureka Server
java -jar services/eureka-server/target/eureka-server-0.0.1-SNAPSHOT.jar --server.port=8761

# 3) Domain Services
java -jar services/client-service/target/client-service-0.0.1-SNAPSHOT.jar --server.port=8081
java -jar services/policy-service/target/policy-service-0.0.1-SNAPSHOT.jar --server.port=8085
java -jar services/contract-service/target/contract-service-0.0.1-SNAPSHOT.jar --server.port=8082
java -jar services/claim-service/target/claim-service-0.0.1-SNAPSHOT.jar --server.port=8086
java -jar services/payment-service/target/payment-service-0.0.1-SNAPSHOT.jar --server.port=8083
java -jar services/notification-service/target/notification-service-0.0.1-SNAPSHOT.jar --server.port=8084

# 4) API Gateway
java -jar services/api-gateway/target/api-gateway-0.0.1-SNAPSHOT.jar --server.port=8222
```