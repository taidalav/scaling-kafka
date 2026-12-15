package com.autosparts.consumer

import com.autosparts.entity.AutoPart
import com.autosparts.repository.jpa.AutoPartJpaRepository
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient

@Service
class ElasticsearchSyncConsumer(
    private val autoPartRepository: AutoPartJpaRepository,
    val containerFactory: ConcurrentKafkaListenerContainerFactory<String, Any>,
    private val webClient: WebClient
) {
    private val log = LoggerFactory.getLogger(ElasticsearchSyncConsumer::class.java)

    @KafkaListener(topics = ["auto-parts-bulk"], groupId = "elasticsearch-sync-group")
    fun syncToElasticsearch(autoParts: List<AutoPart>) {
        log.info("Syncing ${autoParts.size} parts to Elasticsearch")

        try {
            val response = webClient
                .post()
                .uri("http://search-service:8095/api/v1/sync")
                .bodyValue(autoParts)
                .retrieve()
                .bodyToMono<String>()
                .block()

            log.info("Elasticsearch sync response: $response")
        } catch (e: Exception) {
            log.warn("Failed to sync to Elasticsearch: ${e.message}")
        }
    }
}
