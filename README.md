# Spring Boot Cloud - AWS | Azure | GCP

Local development & component tests (Testcontainers) for cloud apps, side by side.

## Modules
Naming: `{framework}-{cloud}-{type}-{emulator}` (see [AGENTS.md](AGENTS.md))

| Module | Cloud | Type | Emulator |
|--------|-------|------|----------|
| [spring-aws-api-floci](spring-aws-api-floci) | AWS | api | Floci |
| [spring-azure-api-floci](spring-azure-api-floci) | Azure | api | Floci |
| [spring-azure-api-native](spring-azure-api-native) | Azure | api | native |
| [spring-gcp-api-floci](spring-gcp-api-floci) | GCP | api | Floci |
| [spring-gcp-api-native](spring-gcp-api-native) | GCP | api | native |

## Local Development Comparison
Comparison done as of 2026-06-20 (native), 2026-12-22 (Floci GCP/Azure)
### AWS (Floci)
| Service  | Docker Image | Init Resource | Init Data |
|----------|--------------|---------------|-----------|
| DynamoDB | ✅ Floci      | ✅ Script      | ✅ Script  |
| S3       | ✅ Floci      | ✅ Script      | ✅ Script  |
| SQS      | ✅ Floci      | ✅ Script      | ✅ Script  |

### Azure (Floci)
Single container `floci/floci-az` (+ Redpanda sidecar for Kafka). No init hooks: scripts run after start.

| Service  | Docker Image | Init Resource | Init Data   |
|----------|--------------|---------------|-------------|
| CosmosDB | ✅ Floci      | ✅ Script      | ✅ Script    |
| Storage  | ✅ Floci      | ✅ Script      | ✅ Script    |
| EventHub | ✅ Floci      | ✅ Script      | ❌No tooling |

### Azure (native)
| Service  | Docker Image | Init Resource | Init Data   |
|----------|--------------|---------------|-------------|
| CosmosDB | ✅ Official   | ✅ Script      | ✅ Script    |
| Storage  | ✅ Official   | ❌No support   | ❌No support |
| EventHub | ✅ Official   | ✅ Config      | ❌No support |


### GCP (Floci)
Single container `floci/floci-gcp`, init hooks (`/etc/floci-gcp/init/ready.d`).

| Service   | Docker Image | Init Resource | Init Data   |
|-----------|--------------|---------------|-------------|
| Firestore | ✅ Floci      | ❌gRPC only    | ❌gRPC only  |
| Storage   | ✅ Floci      | ✅ Script      | ✅ Script    |
| Pub/Sub   | ✅ Floci      | ✅ Script      | ✅ Script    |

### GCP (native)
| Service   | Docker Image | Init Resource | Init Data   |
|-----------|--------------|---------------|-------------|
| Firestore | ✅ Official   | ❌No support   | ❌No support |
| Storage   | ⚠️ Custom    | ✅ Mount       | ✅ Mount     |
| Pub/Sub   | ✅ Official   | ✅ REST        | ✅ REST      |
