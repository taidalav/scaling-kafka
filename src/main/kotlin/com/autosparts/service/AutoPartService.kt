package com.autosparts.service

import com.autosparts.entity.AutoPart
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable

interface AutoPartService {
    fun createAutoPart(autoPart: AutoPart): AutoPart
    fun createAutoParts(autoParts: List<AutoPart>): List<AutoPart>
    fun getAutoPart(id: Long): AutoPart?
    fun getAllAutoParts(pageable: Pageable): Page<AutoPart>
    fun updateAutoPart(id: Long, autoPart: AutoPart): AutoPart?
    fun deleteAutoPart(id: Long)
    fun searchAutoPartsByName(name: String, pageable: Pageable): Page<AutoPart>
    fun searchAutoPartsByPartialName(name: String, pageable: Pageable): Page<AutoPart>
    fun getAutoPartsByCategory(category: String, pageable: Pageable): Page<AutoPart>
    fun getAutoPartsByVehicleMake(vehicleMake: String, pageable: Pageable): Page<AutoPart>
}
