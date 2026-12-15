package com.autosparts.consumer

import com.autosparts.entity.AutoPart
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.stereotype.Service

@Service
class LoggingConsumer(
    val containerFactory: ConcurrentKafkaListenerContainerFactory<String, Any>
) {
    private val log = LoggerFactory.getLogger(LoggingConsumer::class.java)

    @KafkaListener(topics = ["auto-parts-bulk"], containerFactory = "loggingListenerContainerFactory")
    fun consume(autoParts: List<AutoPart>) {
        log.info("Logging consumer - Processing bulk: {} items", autoParts.size)
    }
}
