package bitxon.cloud.spring.aws.api.testcontainers

import com.github.dockerjava.api.command.InspectContainerResponse
import org.testcontainers.containers.GenericContainer
import org.testcontainers.containers.wait.strategy.Wait
import org.testcontainers.images.builder.ImageFromDockerfile
import org.testcontainers.utility.MountableFile
import java.nio.file.Files

private const val PORT = 9297
private const val INIT_FOLDER = "/tmp/init"
private const val EMULATOR_HOME = "/home/emulator/.aws/emulator/$PORT"

/**
 * Official AWS Emulator.
 * - no prebuilt image: built from `aws-emulator/Dockerfile` (RPM + AWS CLI)
 * - no init hooks: init scripts are executed right after start
 * - HTTPS only, self-signed CA generated on each start: its truststore is installed as JVM default
 */
class AwsEmulatorContainer : GenericContainer<AwsEmulatorContainer>(
    ImageFromDockerfile("aws-emulator-local", false)
        .withFileFromClasspath("Dockerfile", "aws-emulator/Dockerfile")
) {

    init {
        withExposedPorts(PORT)
        waitingFor(Wait.forHttps("/__admin/health").allowInsecure())
    }

    fun withInitScripts(folder: MountableFile): AwsEmulatorContainer {
        withCopyToContainer(folder, INIT_FOLDER)
        return this
    }

    override fun containerIsStarted(containerInfo: InspectContainerResponse?) {
        super.containerIsStarted(containerInfo)
        installTruststore()

        val scripts = execInContainer("sh", "-c", "ls $INIT_FOLDER/*.sh 2>/dev/null | sort").stdout.lines().filter { it.isNotBlank() }
        scripts.forEach { script ->
            val result = execInContainer("sh", script)
            logger().info("Init script {}:\n{}{}", script, result.stdout, result.stderr)
            check(result.exitCode == 0) { "Init script $script failed: ${result.stderr}" }
        }
    }

    // Replaces JVM default trust (AWS SDK clients use it), fine for tests: nothing else talks HTTPS
    private fun installTruststore() {
        val truststore = Files.createTempFile("aws-emulator-truststore", ".p12").toFile().apply { deleteOnExit() }
        copyFileFromContainer("$EMULATOR_HOME/truststore.p12", truststore.absolutePath)
        System.setProperty("javax.net.ssl.trustStore", truststore.absolutePath)
        System.setProperty("javax.net.ssl.trustStoreType", "PKCS12")
        System.setProperty("javax.net.ssl.trustStorePassword", "")
    }

    // 127.0.0.1, not localhost: cert SANs are localhost/127.0.0.1 only, and IP forces S3 path-style
    // (localhost -> virtual-host style `bucket.localhost`, not resolvable)
    val endpoint: String
        get() = "https://127.0.0.1:${getMappedPort(PORT)}"

    val defaultAccountId: String
        get() = "000000000000"
}
