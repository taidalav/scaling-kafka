package com.autosparts.service

import com.autosparts.entity.AutoPart
import com.autosparts.repository.jpa.AutoPartJpaRepository
import org.slf4j.LoggerFactory
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class AutoPartServiceImpl(
    private val autoPartRepository: AutoPartJpaRepository
) : AutoPartService {

    private val log = LoggerFactory.getLogger(AutoPartServiceImpl::class.java)

    override fun createAutoPart(autoPart: AutoPart): AutoPart {
        autoPartRepository.save(autoPart)
        return autoPart
    }

    override fun createAutoParts(autoParts: List<AutoPart>): List<AutoPart> {
        return autoPartRepository.saveAll(autoParts)
    }

    override fun getAutoPart(id: Long): AutoPart? {
        return autoPartRepository.findById(id).orElse(null)
    }

    override fun getAllAutoParts(pageable: Pageable): Page<AutoPart> {
        return autoPartRepository.findAll(pageable)
    }

    override fun updateAutoPart(id: Long, autoPart: AutoPart): AutoPart? {
        return autoPartRepository.findById(id).map { existingPart ->
            existingPart.name = autoPart.name
            existingPart.partNumber = autoPart.partNumber
            existingPart.vehicleMake = autoPart.vehicleMake
            existingPart.vehicleModel = autoPart.vehicleModel
            existingPart.year = autoPart.year
            existingPart.category = autoPart.category
            existingPart.price = autoPart.price
            existingPart.quantity = autoPart.quantity
            autoPartRepository.save(existingPart)
        }.orElse(null)
    }

    override fun deleteAutoPart(id: Long) {
        autoPartRepository.deleteById(id)
    }

    override fun searchAutoPartsByName(name: String, pageable: Pageable): Page<AutoPart> {
        return autoPartRepository.findByName(name, pageable)
    }

    override fun searchAutoPartsByPartialName(name: String, pageable: Pageable): Page<AutoPart> {
        return autoPartRepository.findByNameContainingIgnoreCase(name, pageable)
    }

    override fun getAutoPartsByCategory(category: String, pageable: Pageable): Page<AutoPart> {
        return autoPartRepository.findByCategory(category, pageable)
    }

    override fun getAutoPartsByVehicleMake(vehicleMake: String, pageable: Pageable): Page<AutoPart> {
        return autoPartRepository.findByVehicleMake(vehicleMake, pageable)
    }
}
