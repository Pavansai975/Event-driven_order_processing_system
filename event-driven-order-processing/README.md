# Event-Driven Order Processing System

A simple beginner-friendly microservices project built with:

- Java 17
- Spring Boot
- Apache Kafka
- Docker
- In-memory storage

## Architecture

```text
Client
  ↓ REST API
Order Service
  ↓ Kafka topic: order-created
Payment Service
  ↓ Kafka topic: payment-completed
Inventory Service
  ↓ Kafka topic: inventory-updated
Notification Service
```

## Services

| Service | Port | Responsibility |
|---|---:|---|
| Order Service | 8081 | Accepts order REST API and publishes `order-created` event |
| Payment Service | 8082 | Consumes `order-created`, simulates payment, publishes `payment-completed` |
| Inventory Service | 8083 | Consumes `payment-completed`, simulates inventory update, publishes `inventory-updated` |
| Notification Service | 8084 | Consumes `inventory-updated` and logs notification |

## How to run

### 1. Start Kafka

```bash
docker compose up -d
```

### 2. Start each service

Open four terminals.

```bash
cd order-service
mvn spring-boot:run
```

```bash
cd payment-service
mvn spring-boot:run
```

```bash
cd inventory-service
mvn spring-boot:run
```

```bash
cd notification-service
mvn spring-boot:run
```

### 3. Create an order

```bash
curl -X POST http://localhost:8081/orders \
  -H "Content-Type: application/json" \
  -d '{"productId":"P1001","quantity":2,"amount":1200.0}'
```

### Expected flow

1. Order Service creates order.
2. Order Service publishes event to `order-created`.
3. Payment Service consumes order event.
4. Payment Service publishes payment event to `payment-completed`.
5. Inventory Service consumes payment event.
6. Inventory Service publishes inventory event to `inventory-updated`.
7. Notification Service consumes inventory event and logs notification.

## Resume explanation

This project demonstrates event-driven microservices using Java 17, Spring Boot, Kafka, Docker, REST APIs, retry handling, error handling, and structured logging.

## Interview Q&A

### What is a microservice?

A microservice is a small independent service responsible for one business capability. In this project, order, payment, inventory, and notification are separated.

### Why Kafka?

Kafka allows services to communicate asynchronously. Order Service does not directly call Payment Service. It publishes an event, and Payment Service consumes it.

### What is loose coupling?

Loose coupling means services do not depend directly on each other's APIs for every step. They communicate using events.

### What happens if Payment Service is down?

Kafka keeps the event in the topic. When Payment Service comes back, it can consume the pending event.

### What is retry handling?

Retry handling means if event processing fails temporarily, the service retries before giving up.

### Why Docker?

Docker helps run Kafka and services consistently across machines.
