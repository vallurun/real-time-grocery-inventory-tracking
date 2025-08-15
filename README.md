# Real-Time Grocery Inventory Tracking System

Event-driven Spring Boot service that ingests inventory change events (Kafka), aggregates stock by SKU/location,
and (optionally) writes to DynamoDB. Designed as a **starter** you can extend for real deployments.

## Features
- Kafka consumer for `inventory-events` topic
- In-memory aggregation for local testing
- AWS SDK v2 wiring for DynamoDB (stubbed repository)
- Health endpoint: `GET /health`

## Quick Start (Local)
```bash
# prerequisites: Java 17, Maven, local Kafka (or change env to skip consuming)
mvn clean package
java -jar target/inventory-0.0.1-SNAPSHOT.jar
# open http://localhost:8080/health
```

## Environment Variables
- `KAFKA_BOOTSTRAP_SERVERS` (default: `localhost:9092`)
- `INVENTORY_TOPIC` (default: `inventory-events`)
- `AWS_REGION` (default: `us-east-1`)
- `DDB_TABLE` (default: `InventoryTable`)

## Produce a Test Event
```bash
# Example JSON payload for Kafka (value):
{"sku":"APPLE-001","location":"FC-LAX","delta":5,"timestamp":1723560000}
```

## Next Steps
- Persist aggregates to DynamoDB via `DynamoRepository`
- Add idempotency key using record headers + DynamoDB conditional writes
- Build replenishment trigger on low-stock thresholds
```