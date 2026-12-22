# Spring Boot Cloud - AWS | Azure | GCP

Local development & component tests (Testcontainers) for cloud apps, side by side.

## Modules
Naming: `{framework}-{cloud}-{type}-{emulator}` (see [AGENTS.md](AGENTS.md))

| Module | Cloud | Type | Emulator |
|--------|-------|------|----------|
| [spring-aws-api-floci](spring-aws-api-floci) | AWS | api | Floci |
| [spring-aws-api-native](spring-aws-api-native) | AWS | api | native |
| [spring-azure-api-floci](spring-azure-api-floci) | Azure | api | Floci |
| [spring-azure-api-native](spring-azure-api-native) | Azure | api | native |
| [spring-gcp-api-floci](spring-gcp-api-floci) | GCP | api | Floci |
| [spring-gcp-api-native](spring-gcp-api-native) | GCP | api | native |

## Local Development Comparison
As of 2026-12-22.
- **Support**: ✅ works · ⚠️ workaround · ❌ broken
- **Init** (resources + test data): ✅ resources + data · 🟡 resources only · ❌ none;
  via CLI (vendor CLI), REST (curl/HTTP), config (file), mount (files)

| Cloud     | Service   | Floci    | Floci init | Native         | Native init |
|-----------|-----------|----------|------------|----------------|-------------|
| **AWS**   | DynamoDB  | ✅        | ✅ CLI      | ✅ ⁷            | ✅ CLI ⁸     |
|           | S3        | ✅        | ✅ CLI      | ✅ ⁷            | ✅ CLI ⁸     |
|           | SQS       | ✅        | ✅ CLI      | ✅ ⁷            | ✅ CLI ⁸     |
| **Azure** | CosmosDB  | ✅        | ✅ REST     | ✅              | ✅ CLI ¹     |
|           | Blob      | ✅        | ✅ REST     | ✅              | ❌           |
|           | EventHub  | ✅ ²      | 🟡 REST ³   | ❌ Kafka 4.x ⁴  | 🟡 config    |
| **GCP**   | Firestore | ✅        | ❌ ⁵        | ✅              | ❌           |
|           | GCS       | ✅        | ✅ REST     | ⚠️ community ⁶ | ✅ mount     |
|           | Pub/Sub   | ✅        | ✅ REST     | ✅              | ✅ REST      |

**Init hooks**: Floci AWS/GCP ✅ (`start.d`/`ready.d`), Floci Azure ❌ (scripts executed after start: `FlociAzContainerExt`, compose `setup` service), native per emulator (AWS Emulator ❌: `AwsEmulatorContainer`, compose `setup` service)

1. Emulator's built-in shell (`mkdb`, `mkcon`, `mkitem`)
2. Kafka endpoint: Redpanda sidecar, started by Floci via docker socket
3. No Kafka producer tooling in Floci image, so no test data
4. EventHub emulator doesn't support Kafka 4.x protocol (Spring Boot 4), messaging tests disabled
5. Floci Firestore is gRPC-only, nothing to call from scripts
6. `fsouza/fake-gcs-server`, no official GCS emulator
7. Official AWS Emulator: no prebuilt image (built from RPM), HTTPS only with per-run self-signed CA (truststore needed), `--auth off` to accept fixed credentials
8. AWS CLI not bundled, added to built image
