package com.autosparts.service

import com.autosparts.entity.AutoPart
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.SendResult
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

@Service
class KafkaProducerService(
    private val kafkaTemplate: KafkaTemplate<String, Any>
) {

    private val log = LoggerFactory.getLogger(KafkaProducerService::class.java)

    fun sendMessage(topic: String, message: Any): CompletableFuture<SendResult<String, Any>> {
        log.info("Sending message to topic '$topic': $message")
        return kafkaTemplate.send(topic, message)
            .whenComplete { result, ex ->
                if (ex == null) {
                    log.info("Message sent successfully to topic '$topic' with offset: ${result.recordMetadata.offset()}")
                } else {
                    log.error("Failed to send message to topic '$topic': ${ex.message}", ex)
                }
            }
    }

    fun sendAutoPart(autoPart: AutoPart): CompletableFuture<SendResult<String, Any>> {
        return sendMessage("auto-parts-bulk", listOf(autoPart))
    }

    fun sendAutoPartsList(autoParts: List<AutoPart>): CompletableFuture<SendResult<String, Any>> {
        return sendMessage("auto-parts-bulk", autoParts)
    }
}
