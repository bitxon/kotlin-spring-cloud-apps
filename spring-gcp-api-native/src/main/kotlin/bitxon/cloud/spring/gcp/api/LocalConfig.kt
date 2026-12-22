package bitxon.cloud.spring.gcp.api

import com.google.api.gax.core.CredentialsProvider
import com.google.auth.Credentials
import com.google.cloud.NoCredentials
import com.google.cloud.spring.autoconfigure.core.GcpContextAutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@ConditionalOnProperty(name = ["spring.cloud.gcp.development-mode"], havingValue = "true")
class LocalConfig {

    /**
     * Overrides the default [CredentialsProvider] bean supplied by [GcpContextAutoConfiguration] to use a custom
     */
    @Bean
    fun googleCredentials(): CredentialsProvider = CustomNoCredentialsProvider()

    class CustomNoCredentialsProvider : CredentialsProvider {
        override fun getCredentials(): Credentials = NoCredentials.getInstance()
        override fun toString(): String = "CustomNoCredentialsProvider"
    }

}
