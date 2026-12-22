package bitxon.cloud.spring.azure.api.testcontainers

import com.github.dockerjava.api.command.InspectContainerResponse
import io.floci.testcontainers.az.FlociAzContainer
import org.testcontainers.utility.DockerImageName
import org.testcontainers.utility.MountableFile

// -compat image bundles curl (needed by init scripts)
private val DEFAULT_IMAGE: DockerImageName = DockerImageName.parse("floci/floci-az:0.20.0-compat")
private const val INIT_FOLDER = "/etc/floci-az/init"
private const val KAFKA_PORT = 9093 // Redpanda sidecar, published by Floci on a fixed host port

/**
 * Floci Azure has no init hooks (unlike Floci AWS/GCP), so init scripts are executed right after start.
 */
class FlociAzContainerExt : FlociAzContainer(DEFAULT_IMAGE) {

    init {
        withEventHubConfig { it.kafkaEnabled(true).kafkaPort(KAFKA_PORT) } // docker socket is mounted automatically
    }

    fun withInitScripts(folder: MountableFile): FlociAzContainerExt {
        withCopyToContainer(folder, INIT_FOLDER)
        return this
    }

    override fun containerIsStarted(containerInfo: InspectContainerResponse?) {
        super.containerIsStarted(containerInfo)
        System.setProperty("COSMOS.HTTP_CONNECTION_WITHOUT_TLS_ALLOWED", "true") // Floci Cosmos is plain HTTP

        val scripts = execInContainer("sh", "-c", "ls $INIT_FOLDER/*.sh 2>/dev/null | sort").stdout.lines().filter { it.isNotBlank() }
        scripts.forEach { script ->
            val result = execInContainer("sh", script)
            logger().info("Init script {}:\n{}{}", script, result.stdout, result.stderr)
            check(result.exitCode == 0) { "Init script $script failed: ${result.stderr}" }
        }
    }

    val cosmosEndpoint: String
        get() = "$endpoint/$accountName-cosmos"

    val cosmosKey: String // Floci accepts any key
        get() = "C2y6yDjf5/R+ob0N8A7Cgv30VRDJIWEHLM+4QDU5DE2nQ9nDuVTqobD4b8mGGyPMbIZnqyMsEcaGQy67XIw/Jw=="

    val kafkaBootstrapServers: String
        get() = "localhost:$KAFKA_PORT"
}
