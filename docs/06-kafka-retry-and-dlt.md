# 06 - Kafka Retry and Dead Letter Topic (DLT)

## 1. Why Retry Mechanism?

In distributed systems, message processing can fail because of:
- Temporary database failures
- Network connectivity issues
- External service unavailability
- Unexpected application exceptions

Instead of immediately losing a failed message, Kafka consumers can retry processing.

## 2. Retry Configuration

Implemented using Spring Kafka's `DefaultErrorHandler`.

```java
FixedBackOff backOff = new FixedBackOff(2000L, 2L);

return new DefaultErrorHandler(recoverer, backOff);
```

Configuration:
- Retry interval: 2 seconds
- Retry count: 2
- Total processing attempts: 3 (initial attempt + 2 retries)

## 3. Dead Letter Topic (DLT)

When all retry attempts fail, the message is published to a Dead Letter Topic.

Original topic:

`appointments`

Dead Letter Topic:

`appointments.DLT`

Created with 3 partitions to preserve the original partition mapping.

## 4. DeadLetterPublishingRecoverer

Used to publish failed records to the DLT.

```java
DeadLetterPublishingRecoverer recoverer =
    new DeadLetterPublishingRecoverer(
        kafkaTemplate,
        (record, exception) ->
            new TopicPartition(
                record.topic() + ".DLT",
                record.partition()
            )
    );
```

The recoverer:
- Identifies the failed record.
- Builds the destination topic name.
- Preserves the original partition number.
- Publishes the record to the DLT.

## 5. DLT Producer Serialization

The Billing Service requires JSON serialization when publishing failed events.

```properties
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JacksonJsonSerializer
```

## 6. DLT Consumer

Implemented using `@KafkaListener`.

Consumer group:

`billing-dlt-service`

Topic:

`appointments.DLT`

The consumer reads failed appointment events and logs their details for investigation.

## 7. Failure Simulation and Testing

Simulated a billing failure using appointment ID `999`.

Observed behavior:
1. Billing Service attempted to process the event.
2. Processing failed.
3. Spring Kafka retried the message.
4. After retries were exhausted, the message was published to `appointments.DLT`.
5. Verified the JSON event using Kafka Console Consumer.
6. Verified DLT consumption using the Billing DLT Consumer.

Also published test event `1001` directly to the DLT and confirmed successful consumption.

## 8. Important Concepts Learned

- DefaultErrorHandler
- FixedBackOff
- DeadLetterPublishingRecoverer
- Retry and backoff strategies
- Dead Letter Topics
- DLT consumer groups
- JSON serialization for DLT publishing
- Failure isolation in microservices

## 9. Production Considerations

This implementation is a learning demonstration.

A production system should additionally consider:
- Monitoring and alerting for DLT messages.
- Safe manual replay and recovery procedures.
- Idempotent processing.
- Appropriate retry policies for transient versus permanent failures.
- Separate error handling for the DLT consumer.
- Durable storage and investigation of failed events.

**Milestone:** Retry and Dead Letter Topic implementation completed.