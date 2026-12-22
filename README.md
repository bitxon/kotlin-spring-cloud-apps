# Spring Boot Cloud - AWS | Azure | GCP

Local development & component tests (Testcontainers) for cloud apps, side by side.

## Modules
Naming: `{framework}-{cloud}-{type}-{emulator}` (see [AGENTS.md](AGENTS.md))

| Module | Cloud | Type | Emulator |
|--------|-------|------|----------|
| [spring-aws-api-floci](spring-aws-api-floci) | AWS | api | Floci |
| [spring-azure-api-native](spring-azure-api-native) | Azure | api | native |
| [spring-gcp-api-native](spring-gcp-api-native) | GCP | api | native |

## Local Development Comparison
Comparison done as of 2026-06-20
### AWS
| Service  | Docker Image | Init Resource | Init Data |
|----------|--------------|---------------|-----------|
| DynamoDB | ✅ Floci      | ✅ Script      | ✅ Script  |
| S3       | ✅ Floci      | ✅ Script      | ✅ Script  |
| SQS      | ✅ Floci      | ✅ Script      | ✅ Script  |

### Azure
| Service  | Docker Image | Init Resource | Init Data   |
|----------|--------------|---------------|-------------|
| CosmosDB | ✅ Official   | ✅ Script      | ✅ Script    |
| Storage  | ✅ Official   | ❌No support   | ❌No support |
| EventHub | ✅ Official   | ✅ Config      | ❌No support |


### GCP
| Service   | Docker Image | Init Resource | Init Data   |
|-----------|--------------|---------------|-------------|
| Firestore | ✅ Official   | ❌No support   | ❌No support |
| Storage   | ⚠️ Custom    | ✅ Mount       | ✅ Mount     |
| Pub/Sub   | ✅ Official   | ✅ REST        | ✅ REST      |
