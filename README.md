@'
# Spring Boot Kafka Demo

A hands-on project for learning Apache Kafka and implementing production-ready event-driven communication using Java and Spring Boot.

## Technology Stack

- Java
- Spring Boot
- Apache Kafka 4.1.1
- Docker and Docker Compose
- Maven

## Project Progress

### Phase 1: Kafka Fundamentals — Completed

- Kafka broker setup using Docker Compose.
- Kafka running in KRaft mode.
- Created `appointments` topic with 3 partitions.
- Published and consumed messages using Kafka CLI.
- Tested live message delivery.
- Explored consumer groups and committed offsets.
- Tested independent consumer groups.
- Explored partition assignment across multiple consumers.
- Inspected partition offsets and message distribution.

### Phase 2: Spring Boot Integration — In Progress

- Spring Boot project setup.
- Kafka producer implementation.
- Kafka consumer implementation.
- JSON serialization and deserialization.
- Message keys and partitioning.

## Infrastructure

Start Kafka:

```bash
docker compose up -d


## Spring Boot + Apache Kafka Integration

Implemented a Spring Boot application integrated with Apache Kafka using Spring Kafka.

### Features Implemented

- Kafka broker setup using Docker Compose.
- Kafka topic creation with three partitions.
- Kafka Producer using KafkaTemplate.
- Kafka Consumer using @KafkaListener.
- REST API for publishing appointment events.
- Consumer groups and offset management.
- JSON serialization and deserialization.
- Java record-based AppointmentEvent DTO.
- Independent Kafka consumer groups.
- Kafka event consumption using Spring Kafka.
- JSON event deserialization.
- Independent consumer group for billing.
- Retry and Dead Letter Topic (DLT) handling.
- Database-backed idempotent event processing.
- PostgreSQL integration using Spring Data JPA.
- Duplicate event detection using unique event IDs.
- Transactional processing using Spring `@Transactional`.
- Unit testing with JUnit 5 and Mockito.

## Idempotency Implementation

The Billing Service prevents duplicate event processing using a PostgreSQL table named `processed_events`.

Each event contains a unique `eventId`. Before processing, the consumer attempts to insert that ID into PostgreSQL.

- New event: accepted and processed.
- Duplicate event: detected and skipped.

See [Database-Backed Idempotent Kafka Consumer](docs/07-idempotent-consumer.md) for implementation details.

### Application Architecture

REST API
    |
    v
AppointmentController
    |
    v
AppointmentProducer
    |
    v
KafkaTemplate
    |
    v
Apache Kafka (appointments topic)
    |
    v
AppointmentConsumer
    |
    v
Event Processing

### Technology Stack

- Java 25
- Spring Boot 4.2.0
- Spring Kafka
- Apache Kafka 4.1.1
- Maven
- Docker Compose
- REST API
- JSON

### Example Appointment Event

{
  "appointmentId": 203,
  "patientId": 503,
  "doctorId": 103,
  "status": "CONFIRMED"
}

### Project Progress

- [x] Kafka fundamentals
- [x] Topics and partitions
- [x] Producers and consumers using CLI
- [x] Consumer groups and offsets
- [x] Spring Boot Kafka integration
- [x] Java Kafka Producer
- [x] Java Kafka Consumer
- [x] JSON serialization and deserialization
- [x] Multiple microservices communication
- [x] Retry and error handling
- [x] Dead Letter Topics
- [x] Message ordering and delivery guarantees
- [x] Idempotent consumers
- [x] Production-ready Kafka implementation

## Implemented Features

- Kafka event consumption using Spring Kafka.
- JSON event deserialization.
- Independent consumer group for billing.
- Retry and Dead Letter Topic (DLT) handling.
- Database-backed idempotent event processing.
- PostgreSQL integration using Spring Data JPA.
- Duplicate event detection using unique event IDs.
- Transactional processing using Spring `@Transactional`.
- Unit testing with JUnit 5 and Mockito.

## Idempotency Implementation

The Billing Service prevents duplicate event processing using a PostgreSQL table named `processed_events`.

Each event contains a unique `eventId`. Before processing, the consumer attempts to insert that ID into PostgreSQL.

- New event: accepted and processed.
- Duplicate event: detected and skipped.

See [Database-Backed Idempotent Kafka Consumer](docs/01-idempotent-consumer.md) for implementation details.

## Verification

- PostgreSQL table creation verified.
- Duplicate Kafka event delivery tested.
- Only one database record created for the same event ID.
- Unit test passed: `AppointmentBillingConsumerTest`.
- Maven build successful.