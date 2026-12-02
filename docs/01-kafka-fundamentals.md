@'
# 01 - Kafka Fundamentals

## 1. What is Apache Kafka?

Apache Kafka is a distributed event-streaming platform used to build asynchronous, scalable, and fault-tolerant event-driven systems.

Kafka allows applications to publish and subscribe to events without requiring direct communication between services.

## 2. Core Components

### Producer
An application that publishes messages to Kafka topics.

### Consumer
An application that reads messages from Kafka topics.

### Broker
A Kafka server responsible for storing and serving messages.

### Topic
A logical category or stream where messages are stored.

### Partition
A topic is divided into partitions to support scalability and parallel processing.

### Offset
A sequential position identifying a record within a partition.

## 3. Event-Driven Architecture

Example: Appointment booking.

1. Patient books an appointment.
2. Appointment Service publishes an event.
3. Kafka stores the event in the appointments topic.
4. Notification Service consumes the event.
5. Billing Service independently consumes the same event.

## 4. Kafka Architecture

Producer -> Kafka Broker -> Topic -> Consumer

## 5. Why Kafka?

- Asynchronous communication
- Loose coupling between microservices
- Horizontal scalability
- Message persistence
- High-throughput event processing
- Independent consumer groups

## 6. Practical Implementation

Kafka was deployed locally using Docker Compose with Apache Kafka 4.1.1 in KRaft mode.

Bootstrap server: localhost:9092
'@ | Set-Content -Encoding UTF8 docs/01-kafka-fundamentals.md