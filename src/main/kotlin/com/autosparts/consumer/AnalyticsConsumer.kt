package com.autosparts.consumer

import com.autosparts.entity.AutoPart
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.stereotype.Service

@Service
class AnalyticsConsumer(
    val containerFactory: ConcurrentKafkaListenerContainerFactory<String, Any>
) {
    private val log = LoggerFactory.getLogger(AnalyticsConsumer::class.java)

    @KafkaListener(topics = ["auto-parts-bulk"], containerFactory = "analyticsListenerContainerFactory")
    fun consume(autoParts: List<AutoPart>) {
        log.info("Analytics consumer - Processing bulk: {} items", autoParts.size)
    }
}
