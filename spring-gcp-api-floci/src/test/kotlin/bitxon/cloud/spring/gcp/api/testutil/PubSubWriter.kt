package bitxon.cloud.spring.gcp.api.testutil

import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.web.client.RestClient
import java.util.Base64

class PubSubWriter(endpointUrl: String, projectId: String, private val topic: String) {
    private val restClient: RestClient = RestClient.builder()
        .baseUrl("$endpointUrl/v1/projects/$projectId")
        .build()

    fun send(message: String) {
        restClient.post()
            .uri("/topics/$topic:publish")
            .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .body(mapOf("messages" to listOf(mapOf("data" to Base64.getEncoder().encodeToString(message.toByteArray())))))
            .retrieve()
            .toBodilessEntity()
    }
}
