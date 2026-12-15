package com.autosparts.consumer

import com.autosparts.entity.AutoPart
import com.autosparts.repository.jpa.AutoPartJpaRepository
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.stereotype.Service

@Service
class DatabaseConsumer(
    private val autoPartRepository: AutoPartJpaRepository,
    val containerFactory: ConcurrentKafkaListenerContainerFactory<String, Any>
) {
    private val log = LoggerFactory.getLogger(DatabaseConsumer::class.java)

    @KafkaListener(topics = ["auto-parts-bulk"], groupId = "database-sync-group")
    fun consume(autoParts: List<AutoPart>) {
        log.info("Database consumer received: ${autoParts.size} items")
        autoPartRepository.saveAll(autoParts)
        log.info("Saved ${autoParts.size} parts to database")
    }
}
