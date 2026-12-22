package bitxon.cloud.spring.azure.api.run

import bitxon.cloud.spring.azure.api.AzureApplication
import bitxon.cloud.spring.azure.api.TestcontainersConfig
import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<AzureApplication>().with(TestcontainersConfig::class).run(*args)
}
