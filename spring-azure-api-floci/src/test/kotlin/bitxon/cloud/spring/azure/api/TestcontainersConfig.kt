package bitxon.cloud.spring.azure.api

import bitxon.cloud.spring.azure.api.testcontainers.FlociAzContainerExt
import bitxon.cloud.spring.azure.api.testutil.KafkaWriter
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.test.context.DynamicPropertyRegistrar
import org.testcontainers.utility.MountableFile

@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfig {

    @Bean
    fun propertiesOverride(floci: FlociAzContainerExt): DynamicPropertyRegistrar {
        return DynamicPropertyRegistrar { registry ->
            registry.add("spring.cloud.azure.storage.connection-string") { floci.storageConnectionString }

            registry.add("spring.cloud.azure.cosmos.endpoint") { floci.cosmosEndpoint }
            registry.add("spring.cloud.azure.cosmos.key") { floci.cosmosKey }
            registry.add("spring.cloud.azure.cosmos.connection-mode") { "gateway" }

            registry.add("spring.kafka.bootstrap-servers") { floci.kafkaBootstrapServers }
            registry.add("spring.kafka.consumer.bootstrap-servers") { floci.kafkaBootstrapServers }
            registry.add("spring.kafka.properties.security.protocol") { "PLAINTEXT" }
        }
    }

    @Bean // Single container for CosmosDB, Storage, EventHub (+ Redpanda sidecar for Kafka)
    fun flociContainer() = FlociAzContainerExt()
        .withInitScripts(MountableFile.forClasspathResource("scripts"))

    @Bean // This is a test utility bean helps to write messages to Kafka, so we can test our Kafka listeners
    fun kafkaWriter(floci: FlociAzContainerExt): KafkaWriter {
        return KafkaWriter(floci.kafkaBootstrapServers, "students-eventhub")
    }

}
