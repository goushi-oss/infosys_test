package com.test.infosys.data.model

data class POI(
    val id: String,
    val name: String,
    val type: String, // Restaurant / ChargingStation
    val distanceMeters: Double
)
