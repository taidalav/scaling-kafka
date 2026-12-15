package com.autosparts.controller

import com.autosparts.entity.AutoPart
import com.autosparts.service.AutoPartService
import com.autosparts.service.KafkaProducerService
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/autoparts")
class AutoPartController(
    private val autoPartService: AutoPartService,
    private val kafkaProducerService: KafkaProducerService
) {

    @PostMapping
    fun createAutoPart(@RequestBody autoPart: AutoPart): ResponseEntity<AutoPart> {
        val savedPart = autoPartService.createAutoPart(autoPart)
        return ResponseEntity(savedPart, HttpStatus.CREATED)
    }

    @PostMapping("/bulk")
    fun createAutoParts(@RequestBody autoParts: List<AutoPart>): ResponseEntity<List<AutoPart>> {
        val savedParts = autoPartService.createAutoParts(autoParts)
        return ResponseEntity(savedParts, HttpStatus.CREATED)
    }

    @GetMapping("/{id}")
    fun getAutoPart(@PathVariable id: Long): ResponseEntity<AutoPart>? {
        val part = autoPartService.getAutoPart(id)
        return part?.let { ResponseEntity(it, HttpStatus.OK) }
            ?: ResponseEntity(HttpStatus.NOT_FOUND)
    }

    @GetMapping
    fun getAllAutoParts(pageable: Pageable): ResponseEntity<Page<AutoPart>> {
        val parts = autoPartService.getAllAutoParts(pageable)
        return ResponseEntity(parts, HttpStatus.OK)
    }

    @PutMapping("/{id}")
    fun updateAutoPart(@PathVariable id: Long, @RequestBody autoPart: AutoPart): ResponseEntity<AutoPart>? {
        val updatedPart = autoPartService.updateAutoPart(id, autoPart)
        return updatedPart?.let { ResponseEntity(it, HttpStatus.OK) }
            ?: ResponseEntity(HttpStatus.NOT_FOUND)
    }

    @DeleteMapping("/{id}")
    fun deleteAutoPart(@PathVariable id: Long): ResponseEntity<Void> {
        autoPartService.deleteAutoPart(id)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @GetMapping("/search/name")
    fun searchAutoPartsByName(@RequestParam name: String, pageable: Pageable): ResponseEntity<Page<AutoPart>> {
        val parts = autoPartService.searchAutoPartsByName(name, pageable)
        return ResponseEntity(parts, HttpStatus.OK)
    }

    @GetMapping("/search/partial")
    fun searchAutoPartsByPartialName(@RequestParam name: String, pageable: Pageable): ResponseEntity<Page<AutoPart>> {
        val parts = autoPartService.searchAutoPartsByPartialName(name, pageable)
        return ResponseEntity(parts, HttpStatus.OK)
    }

    @GetMapping("/search/category")
    fun getAutoPartsByCategory(@RequestParam category: String, pageable: Pageable): ResponseEntity<Page<AutoPart>> {
        val parts = autoPartService.getAutoPartsByCategory(category, pageable)
        return ResponseEntity(parts, HttpStatus.OK)
    }

    @GetMapping("/search/vehicle-make")
    fun getAutoPartsByVehicleMake(@RequestParam vehicleMake: String, pageable: Pageable): ResponseEntity<Page<AutoPart>> {
        val parts = autoPartService.getAutoPartsByVehicleMake(vehicleMake, pageable)
        return ResponseEntity(parts, HttpStatus.OK)
    }

    @PostMapping("/producer/send")
    fun sendAutoPartToKafka(@RequestBody autoPart: AutoPart): ResponseEntity<Map<String, String>> {
        val future = kafkaProducerService.sendAutoPart(autoPart)
        return ResponseEntity.ok(mapOf("status" to "Message sent", "topic" to "auto-parts-bulk"))
    }

    @PostMapping("/producer/send-bulk")
    fun sendAutoPartsListToKafka(@RequestBody autoParts: List<AutoPart>): ResponseEntity<Map<String, String>> {
        val future = kafkaProducerService.sendAutoPartsList(autoParts)
        return ResponseEntity.ok(mapOf("status" to "Bulk message sent", "topic" to "auto-parts-bulk", "count" to autoParts.size.toString()))
    }
}
