package bitxon.cloud.spring.aws.api.run

import bitxon.cloud.spring.aws.api.AwsApplication
import bitxon.cloud.spring.aws.api.TestcontainersConfig
import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<AwsApplication>()
        .with(TestcontainersConfig::class)
        .run(*args)
}
