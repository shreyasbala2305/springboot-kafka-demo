# Database-Backed Idempotent Kafka Consumer

## 1. Problem

Kafka consumers can receive the same event more than once due to retries, consumer restarts, offset replays, or failures.

If a consumer processes duplicate events without protection, business operations such as billing may execute multiple times.

## 2. Solution

The Billing Service implements database-backed idempotency using PostgreSQL.

Every appointment event contains a unique `eventId`.

Before processing an event, the consumer attempts to insert its ID into the `processed_events` table.

## 3. Database Design

Table: `processed_events`

| Column | Description |
|---|---|
| event_id | Unique event identifier and primary key |
| appointment_id | Associated appointment |
| processed_at | Event processing timestamp |

The primary key on `event_id` prevents duplicate records.

## 4. Duplicate Detection

The repository uses PostgreSQL:

```sql
INSERT INTO processed_events
    (event_id, appointment_id, processed_at)
VALUES
    (:eventId, :appointmentId, CURRENT_TIMESTAMP)
ON CONFLICT (event_id) DO NOTHING;
```

The returned row count determines the result:

- `1`: New event accepted.
- `0`: Duplicate event detected; skip processing.

## 5. Transaction Management

The Kafka listener uses `@Transactional` so the processed-event insertion participates in a database transaction.

If processing fails and the exception causes rollback, the inserted event record is also rolled back.

Kafka offset commits are not automatically atomic with this PostgreSQL transaction. The database uniqueness constraint protects against duplicate processing during redelivery.

## 6. Testing

The implementation was verified through:

- PostgreSQL table and primary-key inspection.
- Publishing the same Kafka event twice.
- Confirming only one business-processing execution.
- Confirming only one database record for the event ID.
- Successful automated unit test.

## 7. Production Considerations

For real billing operations, the billing database update and processed-event insertion should participate in the same database transaction.

External payment-provider operations require their own idempotency strategy, such as using the event ID as the provider's idempotency key.

This implementation demonstrates database-backed idempotent event consumption.