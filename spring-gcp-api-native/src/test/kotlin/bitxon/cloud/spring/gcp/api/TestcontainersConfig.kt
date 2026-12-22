package bitxon.cloud.spring.gcp.api

import bitxon.cloud.spring.gcp.api.testcontainers.PubSubEmulatorContainerExt
import bitxon.cloud.spring.gcp.api.testcontainers.StorageEmulatorContainerExt
import bitxon.cloud.spring.gcp.api.testutil.PubSubWriter
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.test.context.DynamicPropertyRegistrar
import org.testcontainers.gcloud.FirestoreEmulatorContainer
import org.testcontainers.utility.DockerImageName
import org.testcontainers.utility.MountableFile


@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfig {

    @Bean
    fun propertiesOverride(
        firestoreContainer: FirestoreEmulatorContainer,
        pubSubContainer: PubSubEmulatorContainerExt,
        storageContainer: StorageEmulatorContainerExt
    ): DynamicPropertyRegistrar {
        return DynamicPropertyRegistrar { registry ->
            // Common
            registry.add("spring.cloud.gcp.development-mode") { true }
            // Firestore
            registry.add("spring.cloud.gcp.firestore.host-port") { firestoreContainer.emulatorEndpoint }
            // registry.add("spring.cloud.gcp.firestore.emulator.enabled") { "true" }
            // `firestore.emulator.enabled` must stay in application.yaml: it drives @ConditionalOnProperty,
            // evaluated before DynamicPropertyRegistrar values are applied
            // Pub/Sub
            registry.add("spring.cloud.gcp.pubsub.emulator-host") { pubSubContainer.emulatorEndpoint }
            // Storage
            registry.add("spring.cloud.gcp.storage.host") { storageContainer.emulatorEndpoint }
        }
    }

    @Bean
    fun firestoreContainer() =
        FirestoreEmulatorContainer(DockerImageName.parse("gcr.io/google.com/cloudsdktool/google-cloud-cli:emulators"))

    @Bean
    fun storageContainer() = StorageEmulatorContainerExt()
        .withInitData(MountableFile.forClasspathResource("data"))

    @Bean
    fun pubSubContainer() =
        PubSubEmulatorContainerExt(DockerImageName.parse("gcr.io/google.com/cloudsdktool/google-cloud-cli:emulators"))

    @Bean // This is a test utility bean helps to publish messages to Pub/Sub, so we can test our Pub/Sub listeners
    fun pubSubWriter(pubSubContainer: PubSubEmulatorContainerExt): PubSubWriter {
        return PubSubWriter("http://${pubSubContainer.emulatorEndpoint}", "your-project-id", "student-updates")
    }

}
