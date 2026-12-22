package bitxon.cloud.spring.aws.api

import bitxon.cloud.spring.aws.api.testcontainers.AwsEmulatorContainer
import bitxon.cloud.spring.aws.api.testutil.SqsWriter
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.test.context.DynamicPropertyRegistrar
import org.testcontainers.utility.MountableFile

@TestConfiguration(proxyBeanMethods = false)
class TestcontainersConfig {

    @Bean // No Spring Boot @ServiceConnection for AWS Emulator
    fun propertiesOverride(emulator: AwsEmulatorContainer): DynamicPropertyRegistrar {
        return DynamicPropertyRegistrar { registry ->
            registry.add("spring.cloud.aws.endpoint") { emulator.endpoint }
        }
    }

    @Bean // Single container for DynamoDB, S3, SQS
    fun awsEmulator() = AwsEmulatorContainer()
        .withInitScripts(MountableFile.forClasspathResource("scripts"))

    @Bean
    fun sqsWriter(emulator: AwsEmulatorContainer): SqsWriter {
        val queueUrl = "${emulator.endpoint}/${emulator.defaultAccountId}/student-queue"
        return SqsWriter(emulator.endpoint, queueUrl)
    }
}
