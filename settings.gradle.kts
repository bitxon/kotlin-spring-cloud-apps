plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "kotlin-spring-cloud-apps"

include(
    "spring-aws-api-floci",
    "spring-aws-api-native",
    "spring-azure-api-floci",
    "spring-azure-api-native",
    "spring-gcp-api-floci",
    "spring-gcp-api-native"
)
