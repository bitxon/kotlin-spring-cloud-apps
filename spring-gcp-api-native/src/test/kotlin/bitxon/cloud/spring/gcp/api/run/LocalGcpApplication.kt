package bitxon.cloud.spring.gcp.api.run

import bitxon.cloud.spring.gcp.api.GcpApplication
import bitxon.cloud.spring.gcp.api.TestcontainersConfig
import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<GcpApplication>().with(TestcontainersConfig::class).run(*args)
}
