
# 03 - Kafka Producers and Consumers

## 1. Overview

Kafka follows a producer-consumer messaging model.

- **Producer:** Publishes messages to Kafka topics.
- **Consumer:** Subscribes to topics and reads messages.
- **Broker:** Stores and serves published messages.
- **Topic:** Logical stream containing related messages.

In this project, we use an `appointments` topic to exchange appointment booking events.

## 2. Starting a Kafka Producer

We used the Kafka console producer to publish messages.

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-producer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments
```

## 3. Publishing Appointment Events

Sample JSON messages:

```json
{"appointmentId":101,"patientId":501,"doctorId":201,"status":"BOOKED"}
{"appointmentId":102,"patientId":502,"doctorId":202,"status":"BOOKED"}
{"appointmentId":103,"patientId":503,"doctorId":203,"status":"BOOKED"}
```

Additional event published while the consumer was running:

```json
{"appointmentId":104,"patientId":504,"doctorId":204,"status":"BOOKED"}
```

## 4. Starting a Kafka Consumer

The console consumer reads messages from the appointments topic.

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --from-beginning
```

The `--from-beginning` option allows a new consumer without an existing committed group offset to read available records from the earliest offset.

## 5. Testing Live Message Delivery

We performed the following experiment:

1. Started a Kafka consumer.
2. Opened another terminal.
3. Started a Kafka producer.
4. Published a new appointment event.
5. Observed the event in the running consumer.

The consumer successfully received appointment `104` while running.

## 6. Important Kafka Concepts

### Message Persistence

Kafka stores published records in topic partitions. Consuming a record does not automatically delete it.

### Message Ordering

Kafka guarantees ordering within an individual partition, not across all partitions of a topic.

### Independent Consumption

Different consumer groups can independently read the same topic.

### Producer and Consumer Decoupling

Producers do not need to know which applications consume their messages.

## 7. Practical Learning Outcomes

Successfully implemented and verified:

- Kafka console producer.
- Kafka console consumer.
- Publishing JSON-formatted appointment events.
- Reading historical messages.
- Receiving live messages.
- Understanding producer-consumer communication.

## 8. Commands Reference

Start producer:

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-producer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments
```

Start consumer:

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --from-beginning
```

---

**Status:** Completed  
**Next:** Spring Boot Kafka Producer and Consumer Integration
