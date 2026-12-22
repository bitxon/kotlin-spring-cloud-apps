package bitxon.cloud.spring.gcp.api

import bitxon.cloud.spring.gcp.api.testutil.PubSubWriter
import io.floci.testcontainers.gcp.FlociGcpContainer
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.test.context.DynamicPropertyRegistrar
import org.testcontainers.utility.DockerImageName
import org.testcontainers.utility.MountableFile


@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfig {

    @Bean
    fun propertiesOverride(floci: FlociGcpContainer): DynamicPropertyRegistrar {
        return DynamicPropertyRegistrar { registry ->
            // Common
            registry.add("spring.cloud.gcp.development-mode") { true }
            // Firestore
            registry.add("spring.cloud.gcp.firestore.host-port") { floci.emulatorHost }
            // registry.add("spring.cloud.gcp.firestore.emulator.enabled") { "true" }
            // `firestore.emulator.enabled` must stay in application.yaml: it drives @ConditionalOnProperty,
            // evaluated before DynamicPropertyRegistrar values are applied
            // Pub/Sub
            registry.add("spring.cloud.gcp.pubsub.emulator-host") { floci.emulatorHost }
            // Storage
            registry.add("spring.cloud.gcp.storage.host") { floci.endpoint }
        }
    }

    @Bean // Single container for Firestore, Pub/Sub, Storage (gRPC + REST on one port)
    fun flociContainer() =
        // -compat image bundles curl (needed by init scripts); container is ready only after ready.d hooks finish
        FlociGcpContainer(DockerImageName.parse("floci/floci-gcp:0.16.0-compat"))
            .withCopyToContainer(MountableFile.forClasspathResource("scripts"), "/etc/floci-gcp/init/ready.d")

    @Bean // This is a test utility bean helps to publish messages to Pub/Sub, so we can test our Pub/Sub listeners
    fun pubSubWriter(floci: FlociGcpContainer): PubSubWriter {
        return PubSubWriter(floci.endpoint, "your-project-id", "student-updates")
    }

}
