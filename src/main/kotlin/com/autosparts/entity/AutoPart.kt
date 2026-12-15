package com.autosparts.entity

import jakarta.persistence.*

@Entity
@Table(name = "auto_parts")
class AutoPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    var name: String? = null

    var partNumber: String? = null

    var vehicleMake: String? = null

    var vehicleModel: String? = null

    var year: Int? = null

    var category: String? = null

    var price: Double? = null

    var quantity: Int? = null

    override fun toString(): String {
        return "AutoPart(id=$id, name='$name', partNumber='$partNumber', vehicleMake='$vehicleMake', vehicleModel='$vehicleModel', year=$year, category='$category', price=$price, quantity=$quantity)"
    }
}
