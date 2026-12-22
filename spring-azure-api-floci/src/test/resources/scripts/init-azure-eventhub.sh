#!/bin/sh
# Floci Azure has no init hooks: executed by FlociAzContainerExt (tests) or `setup` service (docker compose)
# Kafka endpoint is a Redpanda sidecar started on demand (needs docker socket), published on host port 9093
ENDPOINT=${FLOCI_AZ_ENDPOINT:-http://localhost:4577}/devstoreaccount1-eventhub

echo "Starting EventHub Kafka endpoint..."

# first start may time out while Redpanda image is being pulled -> retry
for i in 1 2 3 4 5; do
  curl -sS -X POST "$ENDPOINT/kafka" | grep -q '"running":true' && break
  echo "Kafka not ready yet, retry #$i"; sleep 2
done

echo "EventHub Kafka endpoint started."
