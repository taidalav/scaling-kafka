package com.autosparts.repository.jpa

import com.autosparts.entity.AutoPart
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface AutoPartJpaRepository : JpaRepository<AutoPart, Long> {
    fun findByName(name: String, pageable: Pageable): Page<AutoPart>
    fun findByNameContainingIgnoreCase(name: String, pageable: Pageable): Page<AutoPart>
    fun findByCategory(category: String, pageable: Pageable): Page<AutoPart>
    fun findByVehicleMake(vehicleMake: String, pageable: Pageable): Page<AutoPart>
}
