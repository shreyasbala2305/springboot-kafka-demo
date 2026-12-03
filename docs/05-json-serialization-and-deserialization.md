
# 05 - JSON Serialization and Deserialization with Spring Kafka

## Overview

Implemented JSON-based communication between Spring Boot applications using Apache Kafka and Spring Kafka.

The application publishes AppointmentEvent Java objects to the `appointments` topic and consumes them as Java objects.

## Architecture

REST API
    |
    v
AppointmentController
    |
    v
AppointmentProducer
    |
    v
KafkaTemplate<String, AppointmentEvent>
    |
    v
JSON Serializer
    |
    v
Kafka Topic: appointments
    |
    v
JSON Deserializer
    |
    v
AppointmentConsumer (@KafkaListener)

## AppointmentEvent DTO

Implemented using a Java record:

- appointmentId
- patientId
- doctorId
- status

## Producer

Used KafkaTemplate<String, AppointmentEvent> to publish Java objects.

Spring Kafka's JacksonJsonSerializer converts the objects into JSON.

## Consumer

Used @KafkaListener to consume messages.

JacksonJsonDeserializer converts incoming JSON into AppointmentEvent objects.

## Configuration

- Kafka broker: localhost:9092
- Topic: appointments
- Consumer group: springboot-notification-service
- Producer serializer: JacksonJsonSerializer
- Consumer deserializer: JacksonJsonDeserializer
- Trusted package: com.backendengineering.kafka.event

## Testing

Published appointment 203 using the REST API.

Test data:

{
  "appointmentId": 203,
  "patientId": 503,
  "doctorId": 103,
  "status": "CONFIRMED"
}

Verified that the Java consumer received and processed the AppointmentEvent object successfully.

Also verified that Kafka stores the appointment events as JSON.

## Key Learnings

- Java object serialization into JSON.
- JSON deserialization into Java records.
- KafkaTemplate with custom value types.
- Spring Kafka JSON serializer and deserializer.
- Asynchronous event-driven communication.
- Consumer group configuration.
