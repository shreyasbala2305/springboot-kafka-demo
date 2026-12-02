
# 04 - Kafka Consumer Groups and Offsets

## 1. Overview

Kafka consumer groups allow multiple consumers to work together to process messages from topic partitions.

A consumer group maintains its own consumption progress, allowing multiple independent applications to consume the same Kafka topic.

In this project, we created two consumer groups:

- `notification-service`
- `billing-service`

Both consume events from the `appointments` topic.

## 2. Creating a Consumer Group

We created the `notification-service` consumer group using:

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --group notification-service \
  --from-beginning
```

Since this was a new consumer group, it read the available historical messages.

## 3. Understanding Consumer Offsets

An offset is a sequential position assigned to a record within a partition.

Kafka tracks committed offsets separately for each consumer group and partition.

The committed offset represents the next record to consume.

Example:

| Consumed Record | Committed Offset |
|---|---|
| 0 | 1 |
| 1 | 2 |
| 2 | 3 |

After consuming records 0, 1, and 2, the committed offset is 3.

## 4. Listing Consumer Groups

Command:

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-consumer-groups.sh \
  --bootstrap-server localhost:9092 \
  --list
```

This command lists the consumer groups known to Kafka.

## 5. Inspecting Consumer Group Offsets

Command:

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-consumer-groups.sh \
  --bootstrap-server localhost:9092 \
  --describe \
  --group notification-service
```

Important columns:

| Column | Description |
|---|---|
| GROUP | Consumer group name |
| TOPIC | Kafka topic |
| PARTITION | Partition number |
| CURRENT-OFFSET | Committed next offset |
| LOG-END-OFFSET | Current end position |
| LAG | Difference between log end and committed offset |

### Consumer Lag

Formula:

`Lag = LOG-END-OFFSET - CURRENT-OFFSET`

A lag of zero indicates that the consumer group has caught up with the available records.

## 6. Consumer Restart and Offset Persistence

We performed the following experiment:

1. Started `notification-service`.
2. Consumed the existing appointment events.
3. Stopped the consumer.
4. Restarted the same consumer group without `--from-beginning`.
5. Published a new appointment event.

The consumer received the new event without replaying the previously consumed records.

This demonstrated how Kafka resumes consumption using committed offsets.

## 7. Independent Consumer Groups

We created another consumer group:

`billing-service`

Command:

```bash
docker exec -it kafka-broker /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --group billing-service \
  --from-beginning
```

The billing-service group independently consumed all five previously published appointment events.

Important points:

- Each consumer group maintains independent offsets.
- One group consuming a message does not prevent another group from consuming it.
- Different microservices can process the same event independently.

## 8. Multiple Consumers in One Group

Our appointments topic contains three partitions.

We started three consumers using the same `notification-service` group ID.

Kafka assigned the partitions across the consumers.

Example assignment observed:

| Consumer | Assigned Partition |
|---|---|
| Consumer 1 | Partition 2 |
| Consumer 2 | Partition 0 |
| Consumer 3 | Partition 1 |

A partition can be assigned to at most one active consumer in the same group at a time.

With three partitions, up to three consumers can actively consume this topic in one group.

An additional consumer would remain idle for this topic while all three partitions are assigned.

## 9. Inspecting Consumer Assignments

Command:

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-consumer-groups.sh \
  --bootstrap-server localhost:9092 \
  --describe \
  --group notification-service \
  --members \
  --verbose
```

This command displays:

- Consumer IDs.
- Client IDs.
- Number of assigned partitions.
- Current partition assignments.

## 10. Understanding Message Keys

Kafka producers can publish records with keys.

The default keyed partitioner uses the message key to determine the target partition.

Conceptually:

`Partition = hash(key) % NumberOfPartitions`

Records with the same key are routed to the same partition, provided the partition count and partitioning strategy remain unchanged.

Example:

```text
Key: appointment-101

BOOKED
CONFIRMED
COMPLETED
```

These events are routed to the same partition under the default keyed partitioning strategy.

This helps maintain ordering for events belonging to the same entity.

## 11. Inspecting Partition Offsets

Get earliest offsets:

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-get-offsets.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --time -2
```

Get latest offsets:

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-get-offsets.sh \
  --bootstrap-server localhost:9092 \
  --topic appointments \
  --time -1
```

The latest offset represents the next offset position after the existing records.

## 12. Practical Learning Outcomes

Successfully explored and verified:

- Consumer group creation.
- Independent consumer groups.
- Committed offset tracking.
- Consumer restart and offset persistence.
- Consumer lag inspection.
- Multiple consumers within a group.
- Partition assignment.
- Partition-based message distribution.
- Message key concepts.

## 13. Production Considerations

- Choose partition counts based on expected throughput and parallelism.
- Monitor consumer lag.
- Handle duplicate message processing safely.
- Use meaningful message keys when entity-level ordering is required.
- Configure appropriate replication across multiple brokers.
- Understand offset commit behaviour when designing reliable consumers.

---

**Status:** Completed  
**Next:** Spring Boot Kafka Producer and Consumer Integration
