@'
# 02 - Kafka Topics and Partitions

## 1. Topic

A topic is a logical stream that stores related messages.

Created topic:

appointments

## 2. Topic Configuration

| Property | Value |
|---|---|
| Topic | appointments |
| Partitions | 3 |
| Replication Factor | 1 |
| Broker | 1 |

## 3. Creating a Topic

```bash
docker exec kafka-broker /opt/kafka/bin/kafka-topics.sh \
  --bootstrap-server localhost:9092 \
  --create \
  --topic appointments \
  --partitions 3 \
  --replication-factor 1