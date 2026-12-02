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